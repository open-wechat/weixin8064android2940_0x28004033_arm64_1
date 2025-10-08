package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83512d = 0;

    public i2(j2 j2Var, h2 h2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83512d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83512d;
        this.f83512d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.utils.s1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
