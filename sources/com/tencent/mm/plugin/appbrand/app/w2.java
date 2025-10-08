package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70969d = 0;

    public w2(x2 x2Var, v2 v2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70969d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70969d;
        this.f70969d = i16 + 1;
        if (i16 == 0) {
            return t.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
