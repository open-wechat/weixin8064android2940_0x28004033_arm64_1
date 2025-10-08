package xv;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f427870d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f427870d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f427870d;
        this.f427870d = i16 + 1;
        if (i16 == 0) {
            return wv.k.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
