package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62288d = 0;

    public i2(j2 j2Var, h2 h2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62288d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62288d;
        this.f62288d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
