package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class va implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f85604d = 0;

    public va(wa waVar, ua uaVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f85604d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f85604d;
        this.f85604d = i16 + 1;
        if (i16 == 0) {
            return j1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
