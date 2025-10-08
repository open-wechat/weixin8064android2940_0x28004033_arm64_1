package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62526d = 0;

    public m6(n6 n6Var, l6 l6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62526d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62526d;
        this.f62526d = i16 + 1;
        if (i16 == 0) {
            return e1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
