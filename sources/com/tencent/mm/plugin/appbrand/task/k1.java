package com.tencent.mm.plugin.appbrand.task;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83877d = 0;

    public k1(l1 l1Var, j1 j1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83877d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83877d;
        this.f83877d = i16 + 1;
        if (i16 == 0) {
            return v1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
