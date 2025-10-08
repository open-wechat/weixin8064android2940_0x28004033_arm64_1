package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p5 implements Iterator {

    /* renamed from: d */
    public int f183677d = 0;

    public p5(q5 q5Var, o5 o5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f183677d < 7;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f183677d;
        this.f183677d = i16 + 1;
        switch (i16) {
            case 0:
                return uj1.c.INSTANCE;
            case 1:
                return qt0.h1.INSTANCE;
            case 2:
                return nx0.m0.INSTANCE;
            case 3:
                return hw2.p.INSTANCE;
            case 4:
                return b54.s.INSTANCE;
            case 5:
                return tb3.j.INSTANCE;
            case 6:
                return com.tencent.mm.plugin.finder.service.y0.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 7");
        }
    }
}
