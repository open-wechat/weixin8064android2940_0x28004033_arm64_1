package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62477d = 0;

    public i6(j6 j6Var, h6 h6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62477d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62477d;
        this.f62477d = i16 + 1;
        if (i16 == 0) {
            return a1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
