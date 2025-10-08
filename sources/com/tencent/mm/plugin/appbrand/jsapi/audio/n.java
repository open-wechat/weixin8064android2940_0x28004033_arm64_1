package com.tencent.mm.plugin.appbrand.jsapi.audio;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f74795d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f74795d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f74795d;
        this.f74795d = i16 + 1;
        if (i16 == 0) {
            return h.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
