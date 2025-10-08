package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62662d = 0;

    public u4(v4 v4Var, t4 t4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62662d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62662d;
        this.f62662d = i16 + 1;
        if (i16 == 0) {
            return a0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
