package com.tencent.luggage.sdk.jsapi.component.service;

import java.util.Iterator;

/* loaded from: classes.dex */
public class a1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f28894d = 0;

    public a1(b1 b1Var, z0 z0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f28894d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f28894d;
        this.f28894d = i16 + 1;
        if (i16 == 0) {
            return b2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
