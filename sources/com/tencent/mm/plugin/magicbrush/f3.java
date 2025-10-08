package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139204d = 0;

    public f3(g3 g3Var, e3 e3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139204d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139204d;
        this.f139204d = i16 + 1;
        if (i16 == 0) {
            return m6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
