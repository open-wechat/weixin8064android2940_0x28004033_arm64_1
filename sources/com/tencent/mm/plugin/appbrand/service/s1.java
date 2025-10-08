package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83609d = 0;

    public s1(t1 t1Var, r1 r1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83609d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83609d;
        this.f83609d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.screenshot.m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
