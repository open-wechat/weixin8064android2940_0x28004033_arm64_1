package com.tencent.mm.ui.tools;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f197270d = 0;

    public n2(o2 o2Var, m2 m2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f197270d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f197270d;
        this.f197270d = i16 + 1;
        if (i16 == 0) {
            return nb.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
