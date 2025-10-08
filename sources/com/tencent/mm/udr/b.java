package com.tencent.mm.udr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f184898d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f184898d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f184898d;
        this.f184898d = i16 + 1;
        if (i16 == 0) {
            return w0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
