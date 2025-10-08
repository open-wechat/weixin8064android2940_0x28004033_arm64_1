package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y6 implements Iterator {

    /* renamed from: d */
    public int f62733d = 0;

    public y6(z6 z6Var, x6 x6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62733d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62733d;
        this.f62733d = i16 + 1;
        if (i16 == 0) {
            return o1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
