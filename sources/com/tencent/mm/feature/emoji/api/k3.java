package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62300d = 0;

    public k3(l3 l3Var, j3 j3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62300d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62300d;
        this.f62300d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.s3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
