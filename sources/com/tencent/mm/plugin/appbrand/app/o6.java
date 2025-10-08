package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70865d = 0;

    public o6(p6 p6Var, n6 n6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70865d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70865d;
        this.f70865d = i16 + 1;
        if (i16 == 0) {
            return y9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
