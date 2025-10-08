package com.tencent.mm.feature.performance;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f63634d = 0;

    public h0(i0 i0Var, g0 g0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f63634d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f63634d;
        this.f63634d = i16 + 1;
        if (i16 == 0) {
            return v1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
