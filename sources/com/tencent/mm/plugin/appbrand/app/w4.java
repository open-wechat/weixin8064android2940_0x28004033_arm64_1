package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70972d = 0;

    public w4(x4 x4Var, v4 v4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70972d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70972d;
        this.f70972d = i16 + 1;
        if (i16 == 0) {
            return l7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
