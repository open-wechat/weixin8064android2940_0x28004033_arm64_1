package com.tencent.mm.feature.finder.live;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62874d = 0;

    public h0(i0 i0Var, g0 g0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62874d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62874d;
        this.f62874d = i16 + 1;
        if (i16 == 0) {
            return e5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
