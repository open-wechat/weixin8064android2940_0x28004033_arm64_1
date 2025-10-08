package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c9 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62396d = 0;

    public c9(d9 d9Var, b9 b9Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62396d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62396d;
        this.f62396d = i16 + 1;
        if (i16 == 0) {
            return a4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
