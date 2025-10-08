package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y5 implements Iterator {

    /* renamed from: d */
    public int f70992d = 0;

    public y5(z5 z5Var, x5 x5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70992d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70992d;
        this.f70992d = i16 + 1;
        if (i16 == 0) {
            return s9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
