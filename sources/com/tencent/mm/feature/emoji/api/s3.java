package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62336d = 0;

    public s3(t3 t3Var, r3 r3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62336d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62336d;
        this.f62336d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.w3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
