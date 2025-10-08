package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139448d = 0;

    public z1(a2 a2Var, y1 y1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139448d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139448d;
        this.f139448d = i16 + 1;
        if (i16 == 0) {
            return l5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
