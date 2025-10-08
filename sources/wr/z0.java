package wr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f416707d = 0;

    public z0(a1 a1Var, y0 y0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f416707d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f416707d;
        this.f416707d = i16 + 1;
        if (i16 == 0) {
            return b4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
