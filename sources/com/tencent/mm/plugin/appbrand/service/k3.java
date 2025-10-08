package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83526d = 0;

    public k3(l3 l3Var, j3 j3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83526d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83526d;
        this.f83526d = i16 + 1;
        if (i16 == 0) {
            return h91.q.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
