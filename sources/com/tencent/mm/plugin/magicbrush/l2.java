package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139320d = 0;

    public l2(m2 m2Var, k2 k2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139320d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139320d;
        this.f139320d = i16 + 1;
        if (i16 == 0) {
            return u5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
