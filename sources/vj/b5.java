package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f382955d = 0;

    public b5(c5 c5Var, a5 a5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f382955d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f382955d;
        this.f382955d = i16 + 1;
        if (i16 == 0) {
            return pa0.q3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
