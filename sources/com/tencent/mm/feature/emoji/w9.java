package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w9 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62706d = 0;

    public w9(x9 x9Var, v9 v9Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62706d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62706d;
        this.f62706d = i16 + 1;
        if (i16 == 0) {
            return ra.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
