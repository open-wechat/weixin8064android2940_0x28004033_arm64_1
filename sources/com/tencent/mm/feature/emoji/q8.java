package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q8 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62600d = 0;

    public q8(r8 r8Var, p8 p8Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62600d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62600d;
        this.f62600d = i16 + 1;
        if (i16 == 0) {
            return s3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
