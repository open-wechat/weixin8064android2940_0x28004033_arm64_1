package com.tencent.mm.plugin.multitask;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f141663d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f141663d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f141663d;
        this.f141663d = i16 + 1;
        if (i16 == 0) {
            return x34.i0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
