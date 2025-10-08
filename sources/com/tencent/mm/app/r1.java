package com.tencent.mm.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f51151d = 0;

    public r1(s1 s1Var, q1 q1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f51151d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f51151d;
        this.f51151d = i16 + 1;
        if (i16 == 0) {
            return iu2.n.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
