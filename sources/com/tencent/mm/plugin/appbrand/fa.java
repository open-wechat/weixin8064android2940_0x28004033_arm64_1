package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class fa implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f73626d = 0;

    public fa(ga gaVar, ea eaVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73626d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f73626d;
        this.f73626d = i16 + 1;
        if (i16 == 0) {
            return g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
