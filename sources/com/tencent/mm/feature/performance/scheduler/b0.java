package com.tencent.mm.feature.performance.scheduler;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f63731d = 0;

    public b0(c0 c0Var, a0 a0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f63731d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f63731d;
        this.f63731d = i16 + 1;
        if (i16 == 0) {
            return f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
