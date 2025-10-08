package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y2 implements Iterator {

    /* renamed from: d */
    public int f62362d = 0;

    public y2(z2 z2Var, x2 x2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62362d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62362d;
        this.f62362d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.e2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
