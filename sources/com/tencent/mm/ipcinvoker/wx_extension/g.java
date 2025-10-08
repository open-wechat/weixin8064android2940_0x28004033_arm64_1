package com.tencent.mm.ipcinvoker.wx_extension;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f64429d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f64429d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f64429d;
        this.f64429d = i16 + 1;
        if (i16 == 0) {
            return z30.j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
