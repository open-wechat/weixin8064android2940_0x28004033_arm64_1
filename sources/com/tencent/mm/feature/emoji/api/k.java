package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62294d = 0;

    public k(l lVar, j jVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62294d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62294d;
        this.f62294d = i16 + 1;
        if (i16 == 0) {
            return gz.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
