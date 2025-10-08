package com.tencent.mm.pluginsdk.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f178977d = 0;

    public d1(e1 e1Var, c1 c1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f178977d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f178977d;
        this.f178977d = i16 + 1;
        if (i16 == 0) {
            return s1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
