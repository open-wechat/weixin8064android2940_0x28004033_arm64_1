package com.tencent.mm.modelbase;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y implements Iterator {

    /* renamed from: d */
    public int f66739d = 0;

    public y(z zVar, x xVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f66739d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f66739d;
        this.f66739d = i16 + 1;
        if (i16 == 0) {
            return ji2.t.INSTANCE;
        }
        if (i16 == 1) {
            return k42.x.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
