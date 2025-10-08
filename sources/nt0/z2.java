package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314563d = 0;

    public z2(a3 a3Var, y2 y2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314563d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314563d;
        this.f314563d = i16 + 1;
        if (i16 == 0) {
            return d0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
