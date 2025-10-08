package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70791d = 0;

    public i3(j3 j3Var, h3 h3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70791d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70791d;
        this.f70791d = i16 + 1;
        if (i16 == 0) {
            return u0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
