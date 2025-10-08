package com.tencent.mm.plugin.appbrand.v8_snapshot;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k0 implements Iterator {

    /* renamed from: d */
    public int f85498d = 0;

    public k0(l0 l0Var, j0 j0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f85498d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f85498d;
        this.f85498d = i16 + 1;
        if (i16 == 0) {
            return e2.INSTANCE;
        }
        if (i16 == 1) {
            return i2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
