package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t5 implements Iterator {

    /* renamed from: d */
    public int f183800d = 0;

    public t5(u5 u5Var, s5 s5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f183800d < 3;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f183800d;
        this.f183800d = i16 + 1;
        if (i16 == 0) {
            return wy1.g.INSTANCE;
        }
        if (i16 == 1) {
            return om.c.INSTANCE;
        }
        if (i16 == 2) {
            return f10.n.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 3");
    }
}
