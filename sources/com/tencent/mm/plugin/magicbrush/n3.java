package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes.dex */
public class n3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139339d = 0;

    public n3(o3 o3Var, m3 m3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139339d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139339d;
        this.f139339d = i16 + 1;
        if (i16 == 0) {
            return y6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
