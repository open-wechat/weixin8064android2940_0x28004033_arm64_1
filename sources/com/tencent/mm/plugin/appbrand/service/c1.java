package com.tencent.mm.plugin.appbrand.service;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83479d = 0;

    public c1(d1 d1Var, b1 b1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83479d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83479d;
        this.f83479d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.v8_snapshot.q.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
