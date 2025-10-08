package com.tencent.mm.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v1 implements Iterator {

    /* renamed from: d */
    public int f51219d = 0;

    public v1(w1 w1Var, u1 u1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f51219d < 6;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f51219d;
        this.f51219d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.performance.z2.INSTANCE;
        }
        if (i16 == 1) {
            return com.tencent.mm.plugin.appbrand.luggage.customize.s.INSTANCE;
        }
        if (i16 == 2) {
            return ky2.y.INSTANCE;
        }
        if (i16 == 3) {
            return com.tencent.mm.plugin.appbrand.app.e.INSTANCE;
        }
        if (i16 == 4) {
            return com.tencent.mm.plugin.appbrand.app.j7.INSTANCE;
        }
        if (i16 == 5) {
            return com.tencent.mm.plugin.appbrand.h1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 6");
    }
}
