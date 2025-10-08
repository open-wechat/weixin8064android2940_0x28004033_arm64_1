package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62246d = 0;

    public a2(b2 b2Var, z1 z1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62246d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62246d;
        this.f62246d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.q1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
