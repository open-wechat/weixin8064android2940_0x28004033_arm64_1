package rx.internal.util.unsafe;

/* loaded from: classes14.dex */
public abstract class ConcurrentSequencedCircularArrayQueue<E> extends ConcurrentCircularArrayQueue<E> {
    private static final long ARRAY_BASE;
    private static final int ELEMENT_SHIFT;
    protected final long[] sequenceBuffer;

    static {
        if (8 != UnsafeAccess.UNSAFE.arrayIndexScale(long[].class)) {
            throw new IllegalStateException("Unexpected long[] element size");
        }
        ELEMENT_SHIFT = ConcurrentCircularArrayQueue.SPARSE_SHIFT + 3;
        ARRAY_BASE = r0.arrayBaseOffset(long[].class) + (32 << (r3 - r2));
    }

    public ConcurrentSequencedCircularArrayQueue(int i16) {
        super(i16);
        int i17 = (int) (this.mask + 1);
        this.sequenceBuffer = new long[(i17 << ConcurrentCircularArrayQueue.SPARSE_SHIFT) + 64];
        for (long j16 = 0; j16 < i17; j16++) {
            soSequence(this.sequenceBuffer, calcSequenceOffset(j16), j16);
        }
    }

    public final long calcSequenceOffset(long j16) {
        return ARRAY_BASE + ((j16 & this.mask) << ELEMENT_SHIFT);
    }

    public final long lvSequence(long[] jArr, long j16) {
        return UnsafeAccess.UNSAFE.getLongVolatile(jArr, j16);
    }

    public final void soSequence(long[] jArr, long j16, long j17) {
        UnsafeAccess.UNSAFE.putOrderedLong(jArr, j16, j17);
    }
}
