package com.tencent.mm.plugin.exdevice.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f93424d = 0;

    public l1(m1 m1Var, k1 k1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f93424d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f93424d;
        this.f93424d = i16 + 1;
        if (i16 == 0) {
            return c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
