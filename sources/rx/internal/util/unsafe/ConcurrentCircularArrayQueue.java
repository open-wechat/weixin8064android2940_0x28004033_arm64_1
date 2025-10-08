package rx.internal.util.unsafe;

import java.util.Iterator;

/* loaded from: classes14.dex */
public abstract class ConcurrentCircularArrayQueue<E> extends ConcurrentCircularArrayQueueL0Pad<E> {
    protected static final int BUFFER_PAD = 32;
    private static final long REF_ARRAY_BASE;
    private static final int REF_ELEMENT_SHIFT;
    protected static final int SPARSE_SHIFT;
    protected final E[] buffer;
    protected final long mask;

    static {
        int iIntValue = Integer.getInteger("sparse.shift", 0).intValue();
        SPARSE_SHIFT = iIntValue;
        int iArrayIndexScale = UnsafeAccess.UNSAFE.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            REF_ELEMENT_SHIFT = iIntValue + 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size");
            }
            REF_ELEMENT_SHIFT = iIntValue + 3;
        }
        REF_ARRAY_BASE = r1.arrayBaseOffset(Object[].class) + (32 << (REF_ELEMENT_SHIFT - iIntValue));
    }

    public ConcurrentCircularArrayQueue(int i16) {
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i16);
        this.mask = iRoundToPowerOfTwo - 1;
        this.buffer = (E[]) new Object[(iRoundToPowerOfTwo << SPARSE_SHIFT) + 64];
    }

    public final long calcElementOffset(long j16) {
        return calcElementOffset(j16, this.mask);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    public final E lpElement(long j16) {
        return lpElement(this.buffer, j16);
    }

    public final E lvElement(long j16) {
        return lvElement(this.buffer, j16);
    }

    public final void soElement(long j16, E e16) {
        soElement(this.buffer, j16, e16);
    }

    public final void spElement(long j16, E e16) {
        spElement(this.buffer, j16, e16);
    }

    public final long calcElementOffset(long j16, long j17) {
        return REF_ARRAY_BASE + ((j16 & j17) << REF_ELEMENT_SHIFT);
    }

    public final E lpElement(E[] eArr, long j16) {
        return (E) UnsafeAccess.UNSAFE.getObject(eArr, j16);
    }

    public final E lvElement(E[] eArr, long j16) {
        return (E) UnsafeAccess.UNSAFE.getObjectVolatile(eArr, j16);
    }

    public final void soElement(E[] eArr, long j16, E e16) {
        UnsafeAccess.UNSAFE.putOrderedObject(eArr, j16, e16);
    }

    public final void spElement(E[] eArr, long j16, E e16) {
        UnsafeAccess.UNSAFE.putObject(eArr, j16, e16);
    }
}
