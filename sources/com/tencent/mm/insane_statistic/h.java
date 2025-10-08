package com.tencent.mm.insane_statistic;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f64297d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f64297d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f64297d;
        this.f64297d = i16 + 1;
        if (i16 == 0) {
            return n.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
