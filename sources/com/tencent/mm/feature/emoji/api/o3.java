package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62318d = 0;

    public o3(p3 p3Var, n3 n3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62318d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62318d;
        this.f62318d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.u3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
