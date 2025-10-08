package com.tencent.mm.wexnet;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f200983d = 0;

    public e(f fVar, d dVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f200983d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f200983d;
        this.f200983d = i16 + 1;
        if (i16 == 0) {
            return b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
