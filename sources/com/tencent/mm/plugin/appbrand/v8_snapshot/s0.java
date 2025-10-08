package com.tencent.mm.plugin.appbrand.v8_snapshot;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f85567d = 0;

    public s0(t0 t0Var, r0 r0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f85567d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f85567d;
        this.f85567d = i16 + 1;
        if (i16 == 0) {
            return s1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
