package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62344d = 0;

    public u2(v2 v2Var, t2 t2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62344d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62344d;
        this.f62344d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.c2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
