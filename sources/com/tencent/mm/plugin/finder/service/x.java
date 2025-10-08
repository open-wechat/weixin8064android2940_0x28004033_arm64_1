package com.tencent.mm.plugin.finder.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f118808d = 0;

    public x(y yVar, w wVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f118808d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f118808d;
        this.f118808d = i16 + 1;
        if (i16 == 0) {
            return y2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
