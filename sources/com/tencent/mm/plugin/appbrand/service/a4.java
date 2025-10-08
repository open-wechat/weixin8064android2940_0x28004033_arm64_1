package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a4 implements Iterator {

    /* renamed from: d */
    public int f83462d = 0;

    public a4(b4 b4Var, z3 z3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83462d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83462d;
        this.f83462d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.appcache.predownload.x0.INSTANCE;
        }
        if (i16 == 1) {
            return com.tencent.mm.plugin.appbrand.appcache.predownload.q0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
