package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70916d = 0;

    public s4(t4 t4Var, r4 r4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70916d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70916d;
        this.f70916d = i16 + 1;
        if (i16 == 0) {
            return j7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
