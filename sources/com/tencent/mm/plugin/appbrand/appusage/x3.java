package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f72238d = 0;

    public x3(y3 y3Var, w3 w3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72238d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72238d;
        this.f72238d = i16 + 1;
        if (i16 == 0) {
            return x.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
