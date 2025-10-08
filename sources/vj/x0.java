package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383320d = 0;

    public x0(y0 y0Var, w0 w0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383320d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383320d;
        this.f383320d = i16 + 1;
        if (i16 == 0) {
            return nt0.j0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
