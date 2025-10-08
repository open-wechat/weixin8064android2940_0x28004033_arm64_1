package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70946d = 0;

    public u3(v3 v3Var, t3 t3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70946d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70946d;
        this.f70946d = i16 + 1;
        if (i16 == 0) {
            return l1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
