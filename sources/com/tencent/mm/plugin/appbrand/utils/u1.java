package com.tencent.mm.plugin.appbrand.utils;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f85327d = 0;

    public u1(v1 v1Var, t1 t1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f85327d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f85327d;
        this.f85327d = i16 + 1;
        if (i16 == 0) {
            return l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
