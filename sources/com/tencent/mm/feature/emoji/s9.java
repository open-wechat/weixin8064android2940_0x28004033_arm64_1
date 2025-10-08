package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s9 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62636d = 0;

    public s9(t9 t9Var, r9 r9Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62636d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62636d;
        this.f62636d = i16 + 1;
        if (i16 == 0) {
            return pa.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
