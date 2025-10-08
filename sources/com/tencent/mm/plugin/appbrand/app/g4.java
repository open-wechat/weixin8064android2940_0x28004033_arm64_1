package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70755d = 0;

    public g4(h4 h4Var, f4 f4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70755d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70755d;
        this.f70755d = i16 + 1;
        if (i16 == 0) {
            return j2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
