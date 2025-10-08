package rx.internal.util.unsafe;

/* loaded from: classes14.dex */
abstract class MpmcArrayQueueProducerField<E> extends MpmcArrayQueueL1Pad<E> {
    private static final long P_INDEX_OFFSET = UnsafeAccess.addressOf(MpmcArrayQueueProducerField.class, "producerIndex");
    private volatile long producerIndex;

    public MpmcArrayQueueProducerField(int i16) {
        super(i16);
    }

    public final boolean casProducerIndex(long j16, long j17) {
        return UnsafeAccess.UNSAFE.compareAndSwapLong(this, P_INDEX_OFFSET, j16, j17);
    }

    public final long lvProducerIndex() {
        return this.producerIndex;
    }
}
