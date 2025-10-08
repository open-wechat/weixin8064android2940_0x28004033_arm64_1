package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes.dex */
public class o7 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62556d = 0;

    public o7(p7 p7Var, n7 n7Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62556d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62556d;
        this.f62556d = i16 + 1;
        if (i16 == 0) {
            return w1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
