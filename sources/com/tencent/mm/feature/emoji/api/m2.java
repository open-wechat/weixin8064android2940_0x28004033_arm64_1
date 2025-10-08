package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62308d = 0;

    public m2(n2 n2Var, l2 l2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62308d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62308d;
        this.f62308d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.y1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
