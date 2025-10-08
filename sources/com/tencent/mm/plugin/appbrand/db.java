package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class db implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f73151d = 0;

    public db(eb ebVar, cb cbVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73151d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f73151d;
        this.f73151d = i16 + 1;
        if (i16 == 0) {
            return i9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
