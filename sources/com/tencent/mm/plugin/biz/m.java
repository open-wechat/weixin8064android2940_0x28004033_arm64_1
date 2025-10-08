package com.tencent.mm.plugin.biz;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f88448d = 0;

    public m(n nVar, l lVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f88448d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f88448d;
        this.f88448d = i16 + 1;
        if (i16 == 0) {
            return a0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
