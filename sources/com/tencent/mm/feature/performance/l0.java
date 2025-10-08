package com.tencent.mm.feature.performance;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f63655d = 0;

    public l0(m0 m0Var, k0 k0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f63655d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f63655d;
        this.f63655d = i16 + 1;
        if (i16 == 0) {
            return b2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
