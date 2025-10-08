package xn5;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;
import rx.internal.util.unsafe.Pow2;

/* loaded from: classes14.dex */
public abstract class a extends AbstractQueue {

    /* renamed from: d */
    public final AtomicReferenceArray f425649d;

    /* renamed from: e */
    public final int f425650e;

    public a(int i16) {
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i16);
        this.f425650e = iRoundToPowerOfTwo - 1;
        this.f425649d = new AtomicReferenceArray(iRoundToPowerOfTwo);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (((c) this).poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        throw new UnsupportedOperationException();
    }
}
