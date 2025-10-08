package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139435d = 0;

    public x2(y2 y2Var, w2 w2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139435d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139435d;
        this.f139435d = i16 + 1;
        if (i16 == 0) {
            return h6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
