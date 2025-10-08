package com.tencent.mm.plugin.messenger.foundation;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139894d = 0;

    public l0(m0 m0Var, k0 k0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139894d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139894d;
        this.f139894d = i16 + 1;
        if (i16 == 0) {
            return w.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
