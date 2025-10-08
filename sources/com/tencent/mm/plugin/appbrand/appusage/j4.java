package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f72081d = 0;

    public j4(k4 k4Var, i4 i4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72081d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72081d;
        this.f72081d = i16 + 1;
        if (i16 == 0) {
            return u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
