package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z4 implements Iterator {

    /* renamed from: d */
    public int f72261d = 0;

    public z4(a5 a5Var, y4 y4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72261d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72261d;
        this.f72261d = i16 + 1;
        if (i16 == 0) {
            return a2.INSTANCE;
        }
        if (i16 == 1) {
            return u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
