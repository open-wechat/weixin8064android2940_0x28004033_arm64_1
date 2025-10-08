package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class aa implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62238d = 0;

    public aa(ba baVar, z9 z9Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62238d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62238d;
        this.f62238d = i16 + 1;
        if (i16 == 0) {
            return ta.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
