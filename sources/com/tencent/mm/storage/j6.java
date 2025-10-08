package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j6 implements Iterator {

    /* renamed from: d */
    public int f183530d = 0;

    public j6(k6 k6Var, i6 i6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f183530d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f183530d;
        this.f183530d = i16 + 1;
        if (i16 == 0) {
            return zt.f.INSTANCE;
        }
        if (i16 == 1) {
            return wb1.c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
