package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383166d = 0;

    public l4(m4 m4Var, k4 k4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383166d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383166d;
        this.f383166d = i16 + 1;
        if (i16 == 0) {
            return f74.k4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
