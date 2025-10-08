package vt2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f386099d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f386099d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f386099d;
        this.f386099d = i16 + 1;
        if (i16 == 0) {
            return rv2.q0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
