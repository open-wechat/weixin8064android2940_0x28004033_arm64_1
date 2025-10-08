package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class ra implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f82683d = 0;

    public ra(sa saVar, qa qaVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f82683d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f82683d;
        this.f82683d = i16 + 1;
        if (i16 == 0) {
            return h1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
