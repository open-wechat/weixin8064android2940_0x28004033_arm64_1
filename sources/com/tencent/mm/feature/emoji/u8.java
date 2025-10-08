package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u8 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62668d = 0;

    public u8(v8 v8Var, t8 t8Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62668d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62668d;
        this.f62668d = i16 + 1;
        if (i16 == 0) {
            return u3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
