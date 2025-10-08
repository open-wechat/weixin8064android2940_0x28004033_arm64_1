package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62700d = 0;

    public w5(x5 x5Var, v5 v5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62700d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62700d;
        this.f62700d = i16 + 1;
        if (i16 == 0) {
            return t0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
