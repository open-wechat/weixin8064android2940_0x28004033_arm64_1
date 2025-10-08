package com.tencent.mm.plugin.appbrand.appcache.predownload;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y implements Iterator {

    /* renamed from: d */
    public int f71508d = 0;

    public y(z zVar, x xVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f71508d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f71508d;
        this.f71508d = i16 + 1;
        if (i16 == 0) {
            return d1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
