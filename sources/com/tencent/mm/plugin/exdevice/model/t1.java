package com.tencent.mm.plugin.exdevice.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f93522d = 0;

    public t1(u1 u1Var, s1 s1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f93522d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f93522d;
        this.f93522d = i16 + 1;
        if (i16 == 0) {
            return n3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
