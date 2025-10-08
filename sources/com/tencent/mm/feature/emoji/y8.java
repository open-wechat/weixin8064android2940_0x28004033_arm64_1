package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y8 implements Iterator {

    /* renamed from: d */
    public int f62736d = 0;

    public y8(z8 z8Var, x8 x8Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62736d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62736d;
        this.f62736d = i16 + 1;
        if (i16 == 0) {
            return w3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
