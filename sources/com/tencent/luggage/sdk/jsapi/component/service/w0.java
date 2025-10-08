package com.tencent.luggage.sdk.jsapi.component.service;

import java.util.Iterator;

/* loaded from: classes.dex */
public class w0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f29059d = 0;

    public w0(x0 x0Var, v0 v0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f29059d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f29059d;
        this.f29059d = i16 + 1;
        if (i16 == 0) {
            return w1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
