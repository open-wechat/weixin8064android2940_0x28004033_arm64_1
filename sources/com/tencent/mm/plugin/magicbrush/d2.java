package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139189d = 0;

    public d2(e2 e2Var, c2 c2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139189d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139189d;
        this.f139189d = i16 + 1;
        if (i16 == 0) {
            return o5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
