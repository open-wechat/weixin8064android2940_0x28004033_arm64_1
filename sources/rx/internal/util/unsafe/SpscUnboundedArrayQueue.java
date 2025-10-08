package rx.internal.util.unsafe;

import java.util.Iterator;
import sun.misc.Unsafe;

/* loaded from: classes14.dex */
public class SpscUnboundedArrayQueue<E> extends SpscUnboundedArrayQueueConsumerField<E> implements QueueProgressIndicators {
    private static final long C_INDEX_OFFSET;
    private static final long P_INDEX_OFFSET;
    private static final long REF_ARRAY_BASE;
    private static final int REF_ELEMENT_SHIFT;
    static final int MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    private static final Object HAS_NEXT = new Object();

    static {
        Unsafe unsafe = UnsafeAccess.UNSAFE;
        int iArrayIndexScale = unsafe.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            REF_ELEMENT_SHIFT = 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size");
            }
            REF_ELEMENT_SHIFT = 3;
        }
        REF_ARRAY_BASE = unsafe.arrayBaseOffset(Object[].class);
        try {
            P_INDEX_OFFSET = unsafe.objectFieldOffset(SpscUnboundedArrayQueueProducerFields.class.getDeclaredField("producerIndex"));
            try {
                C_INDEX_OFFSET = unsafe.objectFieldOffset(SpscUnboundedArrayQueueConsumerField.class.getDeclaredField("consumerIndex"));
            } catch (NoSuchFieldException e16) {
                InternalError internalError = new InternalError();
                internalError.initCause(e16);
                throw internalError;
            }
        } catch (NoSuchFieldException e17) {
            InternalError internalError2 = new InternalError();
            internalError2.initCause(e17);
            throw internalError2;
        }
    }

    public SpscUnboundedArrayQueue(int i16) {
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i16);
        long j16 = iRoundToPowerOfTwo - 1;
        E[] eArr = (E[]) new Object[iRoundToPowerOfTwo + 1];
        this.producerBuffer = eArr;
        this.producerMask = j16;
        adjustLookAheadStep(iRoundToPowerOfTwo);
        this.consumerBuffer = eArr;
        this.consumerMask = j16;
        this.producerLookAhead = j16 - 1;
        soProducerIndex(0L);
    }

    private void adjustLookAheadStep(int i16) {
        this.producerLookAheadStep = Math.min(i16 / 4, MAX_LOOK_AHEAD_STEP);
    }

    private static long calcDirectOffset(long j16) {
        return REF_ARRAY_BASE + (j16 << REF_ELEMENT_SHIFT);
    }

    private static long calcWrappedOffset(long j16, long j17) {
        return calcDirectOffset(j16 & j17);
    }

    private long lvConsumerIndex() {
        return UnsafeAccess.UNSAFE.getLongVolatile(this, C_INDEX_OFFSET);
    }

    private static <E> Object lvElement(E[] eArr, long j16) {
        return UnsafeAccess.UNSAFE.getObjectVolatile(eArr, j16);
    }

    private E[] lvNext(E[] eArr) {
        return (E[]) ((Object[]) lvElement(eArr, calcDirectOffset(eArr.length - 1)));
    }

    private long lvProducerIndex() {
        return UnsafeAccess.UNSAFE.getLongVolatile(this, P_INDEX_OFFSET);
    }

    private E newBufferPeek(E[] eArr, long j16, long j17) {
        this.consumerBuffer = eArr;
        return (E) lvElement(eArr, calcWrappedOffset(j16, j17));
    }

    private E newBufferPoll(E[] eArr, long j16, long j17) {
        this.consumerBuffer = eArr;
        long jCalcWrappedOffset = calcWrappedOffset(j16, j17);
        E e16 = (E) lvElement(eArr, jCalcWrappedOffset);
        if (e16 == null) {
            return null;
        }
        soElement(eArr, jCalcWrappedOffset, null);
        soConsumerIndex(j16 + 1);
        return e16;
    }

    private void resize(E[] eArr, long j16, long j17, E e16, long j18) {
        E[] eArr2 = (E[]) new Object[eArr.length];
        this.producerBuffer = eArr2;
        this.producerLookAhead = (j18 + j16) - 1;
        soElement(eArr2, j17, e16);
        soNext(eArr, eArr2);
        soElement(eArr, j17, HAS_NEXT);
        soProducerIndex(j16 + 1);
    }

    private void soConsumerIndex(long j16) {
        UnsafeAccess.UNSAFE.putOrderedLong(this, C_INDEX_OFFSET, j16);
    }

    private static void soElement(Object[] objArr, long j16, Object obj) {
        UnsafeAccess.UNSAFE.putOrderedObject(objArr, j16, obj);
    }

    private void soNext(E[] eArr, E[] eArr2) {
        soElement(eArr, calcDirectOffset(eArr.length - 1), eArr2);
    }

    private void soProducerIndex(long j16) {
        UnsafeAccess.UNSAFE.putOrderedLong(this, P_INDEX_OFFSET, j16);
    }

    private boolean writeToQueue(E[] eArr, E e16, long j16, long j17) {
        soElement(eArr, j17, e16);
        soProducerIndex(j16 + 1);
        return true;
    }

    @Override // rx.internal.util.unsafe.QueueProgressIndicators
    public long currentConsumerIndex() {
        return lvConsumerIndex();
    }

    @Override // rx.internal.util.unsafe.QueueProgressIndicators
    public long currentProducerIndex() {
        return lvProducerIndex();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public final boolean offer(E e16) {
        if (e16 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        E[] eArr = this.producerBuffer;
        long j16 = this.producerIndex;
        long j17 = this.producerMask;
        long jCalcWrappedOffset = calcWrappedOffset(j16, j17);
        if (j16 < this.producerLookAhead) {
            return writeToQueue(eArr, e16, j16, jCalcWrappedOffset);
        }
        long j18 = this.producerLookAheadStep + j16;
        if (lvElement(eArr, calcWrappedOffset(j18, j17)) == null) {
            this.producerLookAhead = j18 - 1;
            return writeToQueue(eArr, e16, j16, jCalcWrappedOffset);
        }
        if (lvElement(eArr, calcWrappedOffset(1 + j16, j17)) != null) {
            return writeToQueue(eArr, e16, j16, jCalcWrappedOffset);
        }
        resize(eArr, j16, jCalcWrappedOffset, e16, j17);
        return true;
    }

    @Override // java.util.Queue
    public final E peek() {
        E[] eArr = this.consumerBuffer;
        long j16 = this.consumerIndex;
        long j17 = this.consumerMask;
        E e16 = (E) lvElement(eArr, calcWrappedOffset(j16, j17));
        return e16 == HAS_NEXT ? newBufferPeek(lvNext(eArr), j16, j17) : e16;
    }

    @Override // java.util.Queue
    public final E poll() {
        E[] eArr = this.consumerBuffer;
        long j16 = this.consumerIndex;
        long j17 = this.consumerMask;
        long jCalcWrappedOffset = calcWrappedOffset(j16, j17);
        E e16 = (E) lvElement(eArr, jCalcWrappedOffset);
        boolean z16 = e16 == HAS_NEXT;
        if (e16 == null || z16) {
            if (z16) {
                return newBufferPoll(lvNext(eArr), j16, j17);
            }
            return null;
        }
        soElement(eArr, jCalcWrappedOffset, null);
        soConsumerIndex(j16 + 1);
        return e16;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        long jLvConsumerIndex = lvConsumerIndex();
        while (true) {
            long jLvProducerIndex = lvProducerIndex();
            long jLvConsumerIndex2 = lvConsumerIndex();
            if (jLvConsumerIndex == jLvConsumerIndex2) {
                return (int) (jLvProducerIndex - jLvConsumerIndex2);
            }
            jLvConsumerIndex = jLvConsumerIndex2;
        }
    }
}
