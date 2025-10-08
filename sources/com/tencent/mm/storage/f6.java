package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f6 implements Iterator {

    /* renamed from: d */
    public int f183390d = 0;

    public f6(g6 g6Var, e6 e6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f183390d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f183390d;
        this.f183390d = i16 + 1;
        if (i16 == 0) {
            return nx0.w0.INSTANCE;
        }
        if (i16 == 1) {
            return qt0.k1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
