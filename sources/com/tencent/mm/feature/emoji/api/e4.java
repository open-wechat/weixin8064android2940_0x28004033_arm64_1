package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62270d = 0;

    public e4(f4 f4Var, d4 d4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62270d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62270d;
        this.f62270d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.g4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
