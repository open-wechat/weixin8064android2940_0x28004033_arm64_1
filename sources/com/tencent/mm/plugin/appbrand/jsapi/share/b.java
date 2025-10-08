package com.tencent.mm.plugin.appbrand.jsapi.share;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f78207d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f78207d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f78207d;
        this.f78207d = i16 + 1;
        if (i16 == 0) {
            return f3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
