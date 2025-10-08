package com.tencent.mm.plugin.finder.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f118578d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f118578d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f118578d;
        this.f118578d = i16 + 1;
        if (i16 == 0) {
            return y0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
