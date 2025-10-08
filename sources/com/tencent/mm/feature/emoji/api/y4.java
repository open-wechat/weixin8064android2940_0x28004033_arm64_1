package com.tencent.mm.feature.emoji.api;

import com.tencent.mm.feature.emoji.va;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class y4 implements Iterator {

    /* renamed from: d */
    public int f62365d = 0;

    public y4(z4 z4Var, x4 x4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62365d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62365d;
        this.f62365d = i16 + 1;
        if (i16 == 0) {
            return va.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
