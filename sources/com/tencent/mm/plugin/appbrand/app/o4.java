package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70862d = 0;

    public o4(p4 p4Var, n4 n4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70862d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70862d;
        this.f70862d = i16 + 1;
        if (i16 == 0) {
            return q2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
