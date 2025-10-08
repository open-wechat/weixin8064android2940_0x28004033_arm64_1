package com.tencent.mm.feature.appbrand.support;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f61968d = 0;

    public f1(g1 g1Var, e1 e1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f61968d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f61968d;
        this.f61968d = i16 + 1;
        if (i16 == 0) {
            return f0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
