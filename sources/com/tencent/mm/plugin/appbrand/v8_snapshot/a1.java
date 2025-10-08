package com.tencent.mm.plugin.appbrand.v8_snapshot;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f85433d = 0;

    public a1(b1 b1Var, z0 z0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f85433d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f85433d;
        this.f85433d = i16 + 1;
        if (i16 == 0) {
            return i2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
