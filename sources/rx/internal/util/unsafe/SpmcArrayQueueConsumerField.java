package rx.internal.util.unsafe;

/* loaded from: classes14.dex */
abstract class SpmcArrayQueueConsumerField<E> extends SpmcArrayQueueL2Pad<E> {
    protected static final long C_INDEX_OFFSET = UnsafeAccess.addressOf(SpmcArrayQueueConsumerField.class, "consumerIndex");
    private volatile long consumerIndex;

    public SpmcArrayQueueConsumerField(int i16) {
        super(i16);
    }

    public final boolean casHead(long j16, long j17) {
        return UnsafeAccess.UNSAFE.compareAndSwapLong(this, C_INDEX_OFFSET, j16, j17);
    }

    public final long lvConsumerIndex() {
        return this.consumerIndex;
    }
}
