package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83496d = 0;

    public e2(f2 f2Var, d2 d2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83496d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83496d;
        this.f83496d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.app.j2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
