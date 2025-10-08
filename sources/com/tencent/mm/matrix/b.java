package com.tencent.mm.matrix;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f64680d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f64680d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f64680d;
        this.f64680d = i16 + 1;
        if (i16 == 0) {
            return rg.o0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
