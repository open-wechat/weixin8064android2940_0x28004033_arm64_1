package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h5 implements Iterator {

    /* renamed from: d */
    public int f183432d = 0;

    public h5(i5 i5Var, g5 g5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f183432d < 3;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f183432d;
        this.f183432d = i16 + 1;
        if (i16 == 0) {
            return yv.c.INSTANCE;
        }
        if (i16 == 1) {
            return ne4.l.INSTANCE;
        }
        if (i16 == 2) {
            return jp3.o0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 3");
    }
}
