package com.tencent.mm.plugin.appbrand.backgroundfetch;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l1 implements Iterator {

    /* renamed from: d */
    public int f72441d = 0;

    public l1(m1 m1Var, k1 k1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72441d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72441d;
        this.f72441d = i16 + 1;
        if (i16 == 0) {
            return y.INSTANCE;
        }
        if (i16 == 1) {
            return u.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
