package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62312d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62312d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62312d;
        this.f62312d = i16 + 1;
        if (i16 == 0) {
            return hz.b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
