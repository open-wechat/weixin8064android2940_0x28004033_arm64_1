package com.tencent.mm.plugin.sns.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f154936d = 0;

    public u0(v0 v0Var, t0 t0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f154936d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f154936d;
        this.f154936d = i16 + 1;
        if (i16 == 0) {
            return sw3.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
