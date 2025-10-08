package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70919d = 0;

    public s6(t6 t6Var, r6 r6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70919d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70919d;
        this.f70919d = i16 + 1;
        if (i16 == 0) {
            return da.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
