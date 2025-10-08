package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f71392d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f71392d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f71392d;
        this.f71392d = i16 + 1;
        if (i16 == 0) {
            return p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
