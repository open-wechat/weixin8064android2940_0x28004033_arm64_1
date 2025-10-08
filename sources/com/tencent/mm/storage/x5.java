package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f183892d = 0;

    public x5(y5 y5Var, w5 w5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f183892d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f183892d;
        this.f183892d = i16 + 1;
        if (i16 == 0) {
            return ur.r0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
