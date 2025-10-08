package com.tencent.mm.plugin.appbrand.utils;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y1 implements Iterator {

    /* renamed from: d */
    public int f85363d = 0;

    public y1(z1 z1Var, x1 x1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f85363d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f85363d;
        this.f85363d = i16 + 1;
        if (i16 == 0) {
            return v0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
