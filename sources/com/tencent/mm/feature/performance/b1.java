package com.tencent.mm.feature.performance;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f63582d = 0;

    public b1(c1 c1Var, a1 a1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f63582d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f63582d;
        this.f63582d = i16 + 1;
        if (i16 == 0) {
            return h3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
