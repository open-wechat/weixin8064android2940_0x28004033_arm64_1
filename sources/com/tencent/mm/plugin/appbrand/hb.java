package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class hb implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f73845d = 0;

    public hb(ib ibVar, gb gbVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73845d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f73845d;
        this.f73845d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.app.a8.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
