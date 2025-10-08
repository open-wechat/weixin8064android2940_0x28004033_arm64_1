package hu0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f265184d = 0;

    public z1(a2 a2Var, y1 y1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f265184d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f265184d;
        this.f265184d = i16 + 1;
        if (i16 == 0) {
            return ml4.o0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
