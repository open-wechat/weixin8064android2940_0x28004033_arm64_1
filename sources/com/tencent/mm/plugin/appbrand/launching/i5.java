package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f79795d = 0;

    public i5(j5 j5Var, h5 h5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f79795d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f79795d;
        this.f79795d = i16 + 1;
        if (i16 == 0) {
            return ic.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
