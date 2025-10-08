package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e8 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62419d = 0;

    public e8(f8 f8Var, d8 d8Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62419d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62419d;
        this.f62419d = i16 + 1;
        if (i16 == 0) {
            return e2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
