package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62341d = 0;

    public u0(v0 v0Var, t0 t0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62341d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62341d;
        this.f62341d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
