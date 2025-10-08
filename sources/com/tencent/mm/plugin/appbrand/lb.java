package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes.dex */
public class lb implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f80585d = 0;

    public lb(mb mbVar, kb kbVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f80585d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f80585d;
        this.f80585d = i16 + 1;
        if (i16 == 0) {
            return vf.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
