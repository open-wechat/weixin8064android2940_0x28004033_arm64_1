package com.tencent.mm.pluginsdk.model.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y1 implements Iterator {

    /* renamed from: d */
    public int f178919d = 0;

    public y1(z1 z1Var, x1 x1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f178919d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f178919d;
        this.f178919d = i16 + 1;
        if (i16 == 0) {
            return b1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
