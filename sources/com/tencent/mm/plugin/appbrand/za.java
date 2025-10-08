package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class za implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f86937d = 0;

    public za(ab abVar, ya yaVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f86937d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f86937d;
        this.f86937d = i16 + 1;
        if (i16 == 0) {
            return z1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
