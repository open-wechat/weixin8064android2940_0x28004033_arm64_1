package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f77274d = 0;

    public x0(y0 y0Var, w0 w0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77274d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f77274d;
        this.f77274d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.app.u7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
