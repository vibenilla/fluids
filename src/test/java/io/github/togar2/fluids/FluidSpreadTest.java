package io.github.togar2.fluids;

import net.minestom.server.coordinate.BlockVec;
import net.minestom.server.instance.block.Block;
import net.minestom.server.instance.block.BlockFace;
import net.minestom.testing.Env;
import net.minestom.testing.EnvTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@EnvTest
final class FluidSpreadTest {
    @Test
    void waterFallsBeforeSpreadingSideways(Env environment) {
        var instance = environment.createFlatInstance();
        var source = new BlockVec(8, 41, 8);
        instance.loadChunk(0, 0).join();
        instance.setBlock(source, Block.WATER);

        MinestomFluids.tick(instance, source);

        assertEquals(Block.WATER.withProperty("level", "8"), instance.getBlock(source.relative(BlockFace.BOTTOM)));
        assertEquals(Block.AIR, instance.getBlock(source.relative(BlockFace.EAST)));
    }

    @Test
    void lavaFlowingDownIntoWaterFormsStone(Env environment) {
        var instance = environment.createFlatInstance();
        var source = new BlockVec(8, 41, 8);
        var below = source.relative(BlockFace.BOTTOM);
        instance.loadChunk(0, 0).join();
        instance.setBlock(source, Block.LAVA);
        instance.setBlock(below, Block.WATER);

        MinestomFluids.tick(instance, source);

        assertEquals(Block.STONE, instance.getBlock(below));
        assertEquals(Block.LAVA, instance.getBlock(source));
    }
}
