package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139279d = 0;

    public h2(i2 i2Var, g2 g2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139279d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139279d;
        this.f139279d = i16 + 1;
        if (i16 == 0) {
            return r5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
