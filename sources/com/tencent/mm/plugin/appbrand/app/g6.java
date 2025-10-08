package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70758d = 0;

    public g6(h6 h6Var, f6 f6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70758d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70758d;
        this.f70758d = i16 + 1;
        if (i16 == 0) {
            return u9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
