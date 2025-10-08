package com.tencent.mm.modelimage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f67005d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f67005d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f67005d;
        this.f67005d = i16 + 1;
        if (i16 == 0) {
            return q0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
