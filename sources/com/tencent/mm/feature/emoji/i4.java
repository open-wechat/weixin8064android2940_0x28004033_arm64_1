package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62474d = 0;

    public i4(j4 j4Var, h4 h4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62474d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62474d;
        this.f62474d = i16 + 1;
        if (i16 == 0) {
            return f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
