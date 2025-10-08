package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k7 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62500d = 0;

    public k7(l7 l7Var, j7 j7Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62500d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62500d;
        this.f62500d = i16 + 1;
        if (i16 == 0) {
            return u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
