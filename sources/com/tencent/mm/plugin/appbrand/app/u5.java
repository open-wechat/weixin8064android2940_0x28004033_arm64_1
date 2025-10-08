package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70949d = 0;

    public u5(v5 v5Var, t5 t5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70949d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70949d;
        this.f70949d = i16 + 1;
        if (i16 == 0) {
            return g9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
