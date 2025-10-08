package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e7 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70734d = 0;

    public e7(f7 f7Var, d7 d7Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70734d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70734d;
        this.f70734d = i16 + 1;
        if (i16 == 0) {
            return sa.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
