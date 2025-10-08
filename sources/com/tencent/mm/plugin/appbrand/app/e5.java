package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70731d = 0;

    public e5(f5 f5Var, d5 d5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70731d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70731d;
        this.f70731d = i16 + 1;
        if (i16 == 0) {
            return u7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
