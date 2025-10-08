package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class ja implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f74068d = 0;

    public ja(ka kaVar, ia iaVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f74068d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f74068d;
        this.f74068d = i16 + 1;
        if (i16 == 0) {
            return o.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
