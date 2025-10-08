package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62273d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62273d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62273d;
        this.f62273d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.h.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
