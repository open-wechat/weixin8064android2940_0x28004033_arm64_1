package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g7 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62450d = 0;

    public g7(h7 h7Var, f7 f7Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62450d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62450d;
        this.f62450d = i16 + 1;
        if (i16 == 0) {
            return s1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
