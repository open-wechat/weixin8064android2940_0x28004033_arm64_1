package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83623d = 0;

    public u2(v2 v2Var, t2 t2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83623d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83623d;
        this.f83623d = i16 + 1;
        if (i16 == 0) {
            return x35.h0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
