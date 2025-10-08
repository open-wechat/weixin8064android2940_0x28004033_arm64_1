package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c7 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62393d = 0;

    public c7(d7 d7Var, b7 b7Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62393d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62393d;
        this.f62393d = i16 + 1;
        if (i16 == 0) {
            return q1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
