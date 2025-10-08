package com.tencent.mm.plugin.report.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f148827d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f148827d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f148827d;
        this.f148827d = i16 + 1;
        if (i16 == 0) {
            return sl3.p.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
