package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70701d = 0;

    public c6(d6 d6Var, b6 b6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70701d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70701d;
        this.f70701d = i16 + 1;
        if (i16 == 0) {
            return p9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
