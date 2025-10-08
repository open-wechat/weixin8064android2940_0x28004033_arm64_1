package com.tencent.mm.plugin.multitask;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f141689d = 0;

    public s(t tVar, r rVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f141689d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f141689d;
        this.f141689d = i16 + 1;
        if (i16 == 0) {
            return l1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
