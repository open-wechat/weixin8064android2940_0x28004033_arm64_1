package com.tencent.mm.plugin.appbrand.utils;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f85202d = 0;

    public g2(h2 h2Var, f2 f2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f85202d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f85202d;
        this.f85202d = i16 + 1;
        if (i16 == 0) {
            return l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
