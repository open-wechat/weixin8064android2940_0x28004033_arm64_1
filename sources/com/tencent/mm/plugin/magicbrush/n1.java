package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139336d = 0;

    public n1(o1 o1Var, m1 m1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139336d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139336d;
        this.f139336d = i16 + 1;
        if (i16 == 0) {
            return e5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
