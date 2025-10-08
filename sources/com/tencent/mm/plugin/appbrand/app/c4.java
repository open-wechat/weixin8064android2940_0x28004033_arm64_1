package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70698d = 0;

    public c4(d4 d4Var, b4 b4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70698d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70698d;
        this.f70698d = i16 + 1;
        if (i16 == 0) {
            return f2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
