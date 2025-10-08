package com.tencent.mm.plugin.appbrand.appstorage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f71754d = 0;

    public d1(e1 e1Var, c1 c1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f71754d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f71754d;
        this.f71754d = i16 + 1;
        if (i16 == 0) {
            return l3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
