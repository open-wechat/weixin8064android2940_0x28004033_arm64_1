package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62297d = 0;

    public k1(l1 l1Var, j1 j1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62297d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62297d;
        this.f62297d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.x0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
