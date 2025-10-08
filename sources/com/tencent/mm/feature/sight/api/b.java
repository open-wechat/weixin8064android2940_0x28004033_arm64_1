package com.tencent.mm.feature.sight.api;

import java.util.Iterator;
import wh3.u;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f63861d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f63861d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f63861d;
        this.f63861d = i16 + 1;
        if (i16 == 0) {
            return u.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
