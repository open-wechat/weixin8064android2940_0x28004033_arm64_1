package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f71198d = 0;

    public i2(j2 j2Var, h2 h2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f71198d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f71198d;
        this.f71198d = i16 + 1;
        if (i16 == 0) {
            return l9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
