package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314503d = 0;

    public v2(w2 w2Var, u2 u2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314503d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314503d;
        this.f314503d = i16 + 1;
        if (i16 == 0) {
            return y.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
