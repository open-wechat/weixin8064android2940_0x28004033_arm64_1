package com.tencent.mm.plugin.appbrand.backgroundfetch;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p1 implements Iterator {

    /* renamed from: d */
    public int f72470d = 0;

    public p1(q1 q1Var, o1 o1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72470d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72470d;
        this.f72470d = i16 + 1;
        if (i16 == 0) {
            return j0.INSTANCE;
        }
        if (i16 == 1) {
            return n0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
