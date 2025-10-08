package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f183650d = 0;

    public n6(o6 o6Var, m6 m6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f183650d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f183650d;
        this.f183650d = i16 + 1;
        if (i16 == 0) {
            return u9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
