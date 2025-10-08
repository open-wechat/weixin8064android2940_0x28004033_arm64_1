package com.tencent.mm.plugin.emoji.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f92158d = 0;

    public f0(g0 g0Var, e0 e0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f92158d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f92158d;
        this.f92158d = i16 + 1;
        if (i16 == 0) {
            return x0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
