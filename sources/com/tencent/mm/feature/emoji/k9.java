package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k9 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62503d = 0;

    public k9(l9 l9Var, j9 j9Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62503d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62503d;
        this.f62503d = i16 + 1;
        if (i16 == 0) {
            return g4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
