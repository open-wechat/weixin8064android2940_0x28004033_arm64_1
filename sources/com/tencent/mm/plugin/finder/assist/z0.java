package com.tencent.mm.plugin.finder.assist;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f97238d = 0;

    public z0(a1 a1Var, y0 y0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f97238d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f97238d;
        this.f97238d = i16 + 1;
        if (i16 == 0) {
            return k0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
