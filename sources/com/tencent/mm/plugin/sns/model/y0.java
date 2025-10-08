package com.tencent.mm.plugin.sns.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y0 implements Iterator {

    /* renamed from: d */
    public int f155024d = 0;

    public y0(z0 z0Var, x0 x0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f155024d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f155024d;
        this.f155024d = i16 + 1;
        if (i16 == 0) {
            return j5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
