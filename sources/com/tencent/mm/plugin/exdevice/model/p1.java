package com.tencent.mm.plugin.exdevice.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f93496d = 0;

    public p1(q1 q1Var, o1 o1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f93496d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f93496d;
        this.f93496d = i16 + 1;
        if (i16 == 0) {
            return z2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
