package com.tencent.mm.feature.app.extension;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f61896d = 0;

    public g0(h0 h0Var, f0 f0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f61896d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f61896d;
        this.f61896d = i16 + 1;
        if (i16 == 0) {
            return e1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
