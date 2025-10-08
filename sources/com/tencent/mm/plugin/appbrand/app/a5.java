package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70676d = 0;

    public a5(b5 b5Var, z4 z4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70676d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70676d;
        this.f70676d = i16 + 1;
        if (i16 == 0) {
            return p7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
