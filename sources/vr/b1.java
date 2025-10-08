package vr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f385536d = 0;

    public b1(c1 c1Var, a1 a1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f385536d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f385536d;
        this.f385536d = i16 + 1;
        if (i16 == 0) {
            return l50.n.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
