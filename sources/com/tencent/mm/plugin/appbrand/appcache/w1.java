package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w1 implements Iterator {

    /* renamed from: d */
    public int f71614d = 0;

    public w1(x1 x1Var, v1 v1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f71614d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f71614d;
        this.f71614d = i16 + 1;
        if (i16 == 0) {
            return w6.INSTANCE;
        }
        if (i16 == 1) {
            return com.tencent.mm.plugin.appbrand.v8_snapshot.s1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
