package com.tencent.mm.plugin.appbrand.debugger;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f73376d = 0;

    public m(n nVar, l lVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73376d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f73376d;
        this.f73376d = i16 + 1;
        if (i16 == 0) {
            return n21.e.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
