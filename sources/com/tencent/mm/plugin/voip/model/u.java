package com.tencent.mm.plugin.voip.model;

import java.util.Iterator;

/* loaded from: classes.dex */
public class u implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f166758d = 0;

    public u(v vVar, t tVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f166758d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f166758d;
        this.f166758d = i16 + 1;
        if (i16 == 0) {
            return w1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
