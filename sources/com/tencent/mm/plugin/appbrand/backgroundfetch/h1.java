package com.tencent.mm.plugin.appbrand.backgroundfetch;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f72422d = 0;

    public h1(i1 i1Var, g1 g1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72422d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72422d;
        this.f72422d = i16 + 1;
        if (i16 == 0) {
            return n0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
