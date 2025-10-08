package com.tencent.mm.plugin.collect.model.voice;

import ep1.m1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f90739d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f90739d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f90739d;
        this.f90739d = i16 + 1;
        if (i16 == 0) {
            return m1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
