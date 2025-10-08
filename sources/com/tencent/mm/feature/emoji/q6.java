package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62597d = 0;

    public q6(r6 r6Var, p6 p6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62597d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62597d;
        this.f62597d = i16 + 1;
        if (i16 == 0) {
            return i1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
