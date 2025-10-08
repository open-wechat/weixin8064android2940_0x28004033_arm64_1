package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f72118d = 0;

    public n4(o4 o4Var, m4 m4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72118d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72118d;
        this.f72118d = i16 + 1;
        if (i16 == 0) {
            return a2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
