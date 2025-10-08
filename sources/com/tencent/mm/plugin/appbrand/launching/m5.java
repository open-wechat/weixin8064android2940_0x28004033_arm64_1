package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f79899d = 0;

    public m5(n5 n5Var, l5 l5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f79899d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f79899d;
        this.f79899d = i16 + 1;
        if (i16 == 0) {
            return rc.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
