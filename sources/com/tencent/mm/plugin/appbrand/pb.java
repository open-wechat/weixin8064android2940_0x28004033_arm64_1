package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes.dex */
public class pb implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f82222d = 0;

    public pb(qb qbVar, ob obVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f82222d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f82222d;
        this.f82222d = i16 + 1;
        if (i16 == 0) {
            return xf.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
