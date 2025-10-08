package com.tencent.mm.plugin.multitalk.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f141334d = 0;

    public u(v vVar, t tVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f141334d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f141334d;
        this.f141334d = i16 + 1;
        if (i16 == 0) {
            return g3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
