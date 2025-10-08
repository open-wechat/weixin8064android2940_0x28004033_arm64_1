package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139390d = 0;

    public t2(u2 u2Var, s2 s2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139390d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139390d;
        this.f139390d = i16 + 1;
        if (i16 == 0) {
            return f6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
