package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i8 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62480d = 0;

    public i8(j8 j8Var, h8 h8Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62480d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62480d;
        this.f62480d = i16 + 1;
        if (i16 == 0) {
            return g2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
