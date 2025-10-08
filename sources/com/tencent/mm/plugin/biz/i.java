package com.tencent.mm.plugin.biz;

import java.util.Iterator;

/* loaded from: classes.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f88445d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f88445d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f88445d;
        this.f88445d = i16 + 1;
        if (i16 == 0) {
            return y.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
