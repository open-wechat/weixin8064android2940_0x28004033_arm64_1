package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62326d = 0;

    public q2(r2 r2Var, p2 p2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62326d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62326d;
        this.f62326d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.a2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
