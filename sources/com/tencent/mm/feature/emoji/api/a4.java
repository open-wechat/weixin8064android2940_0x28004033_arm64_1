package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62249d = 0;

    public a4(b4 b4Var, z3 z3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62249d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62249d;
        this.f62249d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.c4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
