package com.tencent.luggage.sdk.customize.impl;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f28848d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f28848d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f28848d;
        this.f28848d = i16 + 1;
        if (i16 == 0) {
            return m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
