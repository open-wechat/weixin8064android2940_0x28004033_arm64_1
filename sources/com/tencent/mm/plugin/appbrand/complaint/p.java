package com.tencent.mm.plugin.appbrand.complaint;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f72772d = 0;

    public p(q qVar, o oVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72772d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72772d;
        this.f72772d = i16 + 1;
        if (i16 == 0) {
            return j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
