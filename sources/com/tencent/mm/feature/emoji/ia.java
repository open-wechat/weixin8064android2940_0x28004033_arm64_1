package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class ia implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62483d = 0;

    public ia(ja jaVar, ha haVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62483d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62483d;
        this.f62483d = i16 + 1;
        if (i16 == 0) {
            return xa.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
