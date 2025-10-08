package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f75040d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f75040d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f75040d;
        this.f75040d = i16 + 1;
        if (i16 == 0) {
            return y.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
