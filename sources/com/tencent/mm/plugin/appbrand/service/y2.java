package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y2 implements Iterator {

    /* renamed from: d */
    public int f83648d = 0;

    public y2(z2 z2Var, x2 x2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83648d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83648d;
        this.f83648d = i16 + 1;
        if (i16 == 0) {
            return b31.s.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
