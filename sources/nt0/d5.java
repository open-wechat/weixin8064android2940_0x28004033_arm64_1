package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314164d = 0;

    public d5(e5 e5Var, c5 c5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314164d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314164d;
        this.f314164d = i16 + 1;
        if (i16 == 0) {
            return uf1.c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
