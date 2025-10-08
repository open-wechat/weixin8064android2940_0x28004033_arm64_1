package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383335d = 0;

    public z3(a4 a4Var, y3 y3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383335d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383335d;
        this.f383335d = i16 + 1;
        if (i16 == 0) {
            return f74.d4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
