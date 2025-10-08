package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q5 implements Iterator {

    /* renamed from: d */
    public int f70898d = 0;

    public q5(r5 r5Var, p5 p5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70898d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70898d;
        this.f70898d = i16 + 1;
        if (i16 == 0) {
            return d9.INSTANCE;
        }
        if (i16 == 1) {
            return a9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
