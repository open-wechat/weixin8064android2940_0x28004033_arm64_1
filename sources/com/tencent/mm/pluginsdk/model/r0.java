package com.tencent.mm.pluginsdk.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f179140d = 0;

    public r0(s0 s0Var, q0 q0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f179140d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f179140d;
        this.f179140d = i16 + 1;
        if (i16 == 0) {
            return k0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
