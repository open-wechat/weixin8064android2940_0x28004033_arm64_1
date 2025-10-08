package com.tencent.mm.pluginsdk.ui;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n0 implements Iterator {

    /* renamed from: d */
    public int f180484d = 0;

    public n0(o0 o0Var, m0 m0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f180484d < 5;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f180484d;
        this.f180484d = i16 + 1;
        if (i16 == 0) {
            return vj1.j.INSTANCE;
        }
        if (i16 == 1) {
            return iu2.k.INSTANCE;
        }
        if (i16 == 2) {
            return a54.v.INSTANCE;
        }
        if (i16 == 3) {
            return kw2.n.INSTANCE;
        }
        if (i16 == 4) {
            return oe2.d0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 5");
    }
}
