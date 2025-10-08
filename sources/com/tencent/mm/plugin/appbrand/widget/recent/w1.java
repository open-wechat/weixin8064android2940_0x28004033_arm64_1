package com.tencent.mm.plugin.appbrand.widget.recent;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f86805d = 0;

    public w1(x1 x1Var, v1 v1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f86805d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f86805d;
        this.f86805d = i16 + 1;
        if (i16 == 0) {
            return p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
