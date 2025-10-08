package com.tencent.mm.modelimage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f66816d = 0;

    public a0(b0 b0Var, z zVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f66816d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f66816d;
        this.f66816d = i16 + 1;
        if (i16 == 0) {
            return e2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
