package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y0 implements Iterator {

    /* renamed from: d */
    public int f71664d = 0;

    public y0(z0 z0Var, x0 x0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f71664d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f71664d;
        this.f71664d = i16 + 1;
        if (i16 == 0) {
            return a5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
