package com.tencent.mm.plugin.appbrand.report;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83331d = 0;

    public x1(y1 y1Var, w1 w1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83331d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83331d;
        this.f83331d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.trade.c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
