package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62630d = 0;

    public s5(t5 t5Var, r5 r5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62630d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62630d;
        this.f62630d = i16 + 1;
        if (i16 == 0) {
            return r0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
