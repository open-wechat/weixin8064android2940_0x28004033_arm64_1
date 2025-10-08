package com.tencent.mm.plugin.teenmode.ui;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a2 implements Iterator {

    /* renamed from: d */
    public int f163025d = 0;

    public a2(b2 b2Var, z1 z1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f163025d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f163025d;
        this.f163025d = i16 + 1;
        if (i16 == 0) {
            return r1.INSTANCE;
        }
        if (i16 == 1) {
            return o1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
