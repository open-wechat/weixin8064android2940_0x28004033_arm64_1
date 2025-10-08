package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f382949d = 0;

    public b1(c1 c1Var, a1 a1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f382949d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f382949d;
        this.f382949d = i16 + 1;
        if (i16 == 0) {
            return nt0.m0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
