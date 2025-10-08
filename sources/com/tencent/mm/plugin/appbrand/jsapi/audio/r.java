package com.tencent.mm.plugin.appbrand.jsapi.audio;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f74809d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f74809d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f74809d;
        this.f74809d = i16 + 1;
        if (i16 == 0) {
            return p3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
