package com.tencent.mm.plugin.appbrand.v8_snapshot;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y implements Iterator {

    /* renamed from: d */
    public int f85596d = 0;

    public y(z zVar, x xVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f85596d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f85596d;
        this.f85596d = i16 + 1;
        if (i16 == 0) {
            return m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
