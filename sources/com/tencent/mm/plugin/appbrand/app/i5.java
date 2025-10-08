package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70794d = 0;

    public i5(j5 j5Var, h5 h5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70794d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70794d;
        this.f70794d = i16 + 1;
        if (i16 == 0) {
            return a8.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
