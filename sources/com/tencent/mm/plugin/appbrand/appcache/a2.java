package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f71049d = 0;

    public a2(b2 b2Var, z1 z1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f71049d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f71049d;
        this.f71049d = i16 + 1;
        if (i16 == 0) {
            return d8.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
