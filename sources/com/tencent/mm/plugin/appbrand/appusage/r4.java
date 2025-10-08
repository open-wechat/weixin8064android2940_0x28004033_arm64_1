package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r4 implements Iterator {

    /* renamed from: d */
    public int f72142d = 0;

    public r4(s4 s4Var, q4 q4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72142d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72142d;
        this.f72142d = i16 + 1;
        if (i16 == 0) {
            return x.INSTANCE;
        }
        if (i16 == 1) {
            return e0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
