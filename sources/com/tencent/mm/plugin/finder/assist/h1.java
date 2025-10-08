package com.tencent.mm.plugin.finder.assist;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f96711d = 0;

    public h1(i1 i1Var, g1 g1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f96711d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f96711d;
        this.f96711d = i16 + 1;
        if (i16 == 0) {
            return e3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
