package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62497d = 0;

    public k5(l5 l5Var, j5 j5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62497d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62497d;
        this.f62497d = i16 + 1;
        if (i16 == 0) {
            return n0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
