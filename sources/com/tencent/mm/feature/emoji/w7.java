package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w7 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62703d = 0;

    public w7(x7 x7Var, v7 v7Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62703d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62703d;
        this.f62703d = i16 + 1;
        if (i16 == 0) {
            return a2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
