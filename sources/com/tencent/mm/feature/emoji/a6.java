package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62232d = 0;

    public a6(b6 b6Var, z5 z5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62232d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62232d;
        this.f62232d = i16 + 1;
        if (i16 == 0) {
            return v0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
