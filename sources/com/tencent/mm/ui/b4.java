package com.tencent.mm.ui;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f185612d = 0;

    public b4(c4 c4Var, a4 a4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f185612d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f185612d;
        this.f185612d = i16 + 1;
        if (i16 == 0) {
            return r8.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
