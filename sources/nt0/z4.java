package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z4 implements Iterator {

    /* renamed from: d */
    public int f314566d = 0;

    public z4(a5 a5Var, y4 y4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314566d < 3;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314566d;
        this.f314566d = i16 + 1;
        if (i16 == 0) {
            return xk4.t.INSTANCE;
        }
        if (i16 == 1) {
            return lx2.r.INSTANCE;
        }
        if (i16 == 2) {
            return wk4.j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 3");
    }
}
