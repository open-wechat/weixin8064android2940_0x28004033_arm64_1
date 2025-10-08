package com.tencent.mm.feature.emoji;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class ea implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62422d = 0;

    public ea(fa faVar, da daVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62422d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62422d;
        this.f62422d = i16 + 1;
        if (i16 == 0) {
            return va.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
