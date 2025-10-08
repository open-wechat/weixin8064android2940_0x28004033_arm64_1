package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g9 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62453d = 0;

    public g9(h9 h9Var, f9 f9Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62453d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62453d;
        this.f62453d = i16 + 1;
        if (i16 == 0) {
            return c4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
