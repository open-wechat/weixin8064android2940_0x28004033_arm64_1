package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70810d = 0;

    public k4(l4 l4Var, j4 j4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70810d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70810d;
        this.f70810d = i16 + 1;
        if (i16 == 0) {
            return m2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
