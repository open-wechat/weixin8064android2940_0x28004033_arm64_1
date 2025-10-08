package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m8 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62529d = 0;

    public m8(n8 n8Var, l8 l8Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62529d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62529d;
        this.f62529d = i16 + 1;
        if (i16 == 0) {
            return m2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
