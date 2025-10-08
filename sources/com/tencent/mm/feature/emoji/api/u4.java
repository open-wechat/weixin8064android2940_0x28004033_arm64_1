package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62347d = 0;

    public u4(v4 v4Var, t4 t4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62347d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62347d;
        this.f62347d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.smiley.y1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
