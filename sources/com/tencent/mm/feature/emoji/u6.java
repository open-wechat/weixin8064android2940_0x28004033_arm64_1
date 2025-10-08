package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62665d = 0;

    public u6(v6 v6Var, t6 t6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62665d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62665d;
        this.f62665d = i16 + 1;
        if (i16 == 0) {
            return m1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
