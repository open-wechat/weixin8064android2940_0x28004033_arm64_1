package com.tencent.mm.plugin.luckymoney.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f136814d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f136814d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f136814d;
        this.f136814d = i16 + 1;
        if (i16 == 0) {
            return s0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
