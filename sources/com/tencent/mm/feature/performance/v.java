package com.tencent.mm.feature.performance;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f63797d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f63797d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f63797d;
        this.f63797d = i16 + 1;
        if (i16 == 0) {
            return r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
