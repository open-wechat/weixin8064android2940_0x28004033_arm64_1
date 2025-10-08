package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383338d = 0;

    public z5(a6 a6Var, y5 y5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383338d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383338d;
        this.f383338d = i16 + 1;
        if (i16 == 0) {
            return pa0.f4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
