package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139417d = 0;

    public v1(w1 w1Var, u1 u1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139417d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139417d;
        this.f139417d = i16 + 1;
        if (i16 == 0) {
            return j5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
