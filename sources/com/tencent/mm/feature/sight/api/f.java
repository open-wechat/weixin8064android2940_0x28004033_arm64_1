package com.tencent.mm.feature.sight.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f63864d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f63864d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f63864d;
        this.f63864d = i16 + 1;
        if (i16 == 0) {
            return n90.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
