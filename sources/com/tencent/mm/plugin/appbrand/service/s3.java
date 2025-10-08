package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s3 implements Iterator {

    /* renamed from: d */
    public int f83612d = 0;

    public s3(t3 t3Var, r3 r3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83612d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83612d;
        this.f83612d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.appcache.predownload.export.d0.INSTANCE;
        }
        if (i16 == 1) {
            return com.tencent.mm.plugin.appbrand.appcache.predownload.export.p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
