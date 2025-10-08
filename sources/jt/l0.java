package jt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f284095d = 0;

    public l0(m0 m0Var, k0 k0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f284095d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f284095d;
        this.f284095d = i16 + 1;
        if (i16 == 0) {
            return ht.p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
