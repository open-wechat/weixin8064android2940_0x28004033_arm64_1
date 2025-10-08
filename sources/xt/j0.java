package xt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f427552d = 0;

    public j0(k0 k0Var, i0 i0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f427552d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f427552d;
        this.f427552d = i16 + 1;
        if (i16 == 0) {
            return d.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
