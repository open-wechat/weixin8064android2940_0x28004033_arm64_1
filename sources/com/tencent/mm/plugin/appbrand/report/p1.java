package com.tencent.mm.plugin.appbrand.report;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83035d = 0;

    public p1(q1 q1Var, o1 o1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83035d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83035d;
        this.f83035d = i16 + 1;
        if (i16 == 0) {
            return i0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
