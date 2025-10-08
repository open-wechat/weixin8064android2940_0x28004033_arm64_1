package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f183601d = 0;

    public l5(m5 m5Var, k5 k5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f183601d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f183601d;
        this.f183601d = i16 + 1;
        if (i16 == 0) {
            return m4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
