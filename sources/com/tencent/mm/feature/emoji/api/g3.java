package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62279d = 0;

    public g3(h3 h3Var, f3 f3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62279d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62279d;
        this.f62279d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.m2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
