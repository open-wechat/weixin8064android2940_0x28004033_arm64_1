package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s7 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62633d = 0;

    public s7(t7 t7Var, r7 r7Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62633d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62633d;
        this.f62633d = i16 + 1;
        if (i16 == 0) {
            return y1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
