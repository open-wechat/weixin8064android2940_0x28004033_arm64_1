package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w3 implements Iterator {

    /* renamed from: d */
    public int f83641d = 0;

    public w3(x3 x3Var, v3 v3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83641d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83641d;
        this.f83641d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.appcache.predownload.export.i1.INSTANCE;
        }
        if (i16 == 1) {
            return com.tencent.mm.plugin.appbrand.appcache.predownload.export.a1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
