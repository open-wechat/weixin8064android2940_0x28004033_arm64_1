package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83482d = 0;

    public c3(d3 d3Var, b3 b3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83482d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83482d;
        this.f83482d = i16 + 1;
        if (i16 == 0) {
            return h21.o3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
