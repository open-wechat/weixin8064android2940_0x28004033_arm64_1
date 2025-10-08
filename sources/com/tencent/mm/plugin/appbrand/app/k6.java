package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70813d = 0;

    public k6(l6 l6Var, j6 j6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70813d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70813d;
        this.f70813d = i16 + 1;
        if (i16 == 0) {
            return w9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
