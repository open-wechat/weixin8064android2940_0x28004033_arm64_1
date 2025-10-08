package com.tencent.mm.plugin.offline;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f143652d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f143652d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f143652d;
        this.f143652d = i16 + 1;
        if (i16 == 0) {
            return e0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
