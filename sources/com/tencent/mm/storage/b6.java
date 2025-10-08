package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b6 implements Iterator {

    /* renamed from: d */
    public int f183255d = 0;

    public b6(c6 c6Var, a6 a6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f183255d < 4;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f183255d;
        this.f183255d = i16 + 1;
        if (i16 == 0) {
            return nx0.t0.INSTANCE;
        }
        if (i16 == 1) {
            return fd3.k.INSTANCE;
        }
        if (i16 == 2) {
            return ux.c.INSTANCE;
        }
        if (i16 == 3) {
            return qt0.u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 4");
    }
}
