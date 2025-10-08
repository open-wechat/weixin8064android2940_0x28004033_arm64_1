package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62305d = 0;

    public m0(n0 n0Var, l0 l0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62305d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62305d;
        this.f62305d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.l0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
