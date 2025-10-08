package com.tencent.mm.plugin.appbrand.ui;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class jc implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f84585d = 0;

    public jc(kc kcVar, ic icVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f84585d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f84585d;
        this.f84585d = i16 + 1;
        if (i16 == 0) {
            return od.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
