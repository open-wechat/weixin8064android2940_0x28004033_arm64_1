package com.tencent.mm.feature.finder.live;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62837d = 0;

    public f1(g1 g1Var, e1 e1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62837d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62837d;
        this.f62837d = i16 + 1;
        if (i16 == 0) {
            return k6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
