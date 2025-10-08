package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a8 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62235d = 0;

    public a8(b8 b8Var, z7 z7Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62235d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62235d;
        this.f62235d = i16 + 1;
        if (i16 == 0) {
            return c2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
