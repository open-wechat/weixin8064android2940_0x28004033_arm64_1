package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83546d = 0;

    public m2(n2 n2Var, l2 l2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83546d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83546d;
        this.f83546d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.report.m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
