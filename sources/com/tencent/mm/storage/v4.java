package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v4 implements Iterator {

    /* renamed from: d */
    public int f183837d = 0;

    public v4(w4 w4Var, u4 u4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f183837d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f183837d;
        this.f183837d = i16 + 1;
        if (i16 == 0) {
            return st0.a0.INSTANCE;
        }
        if (i16 == 1) {
            return st0.i0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
