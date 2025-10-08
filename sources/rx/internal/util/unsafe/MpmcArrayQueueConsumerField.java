package rx.internal.util.unsafe;

/* loaded from: classes14.dex */
abstract class MpmcArrayQueueConsumerField<E> extends MpmcArrayQueueL2Pad<E> {
    private static final long C_INDEX_OFFSET = UnsafeAccess.addressOf(MpmcArrayQueueConsumerField.class, "consumerIndex");
    private volatile long consumerIndex;

    public MpmcArrayQueueConsumerField(int i16) {
        super(i16);
    }

    public final boolean casConsumerIndex(long j16, long j17) {
        return UnsafeAccess.UNSAFE.compareAndSwapLong(this, C_INDEX_OFFSET, j16, j17);
    }

    public final long lvConsumerIndex() {
        return this.consumerIndex;
    }
}
