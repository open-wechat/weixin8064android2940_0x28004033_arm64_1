package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f76953d = 0;

    public f1(g1 g1Var, e1 e1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f76953d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f76953d;
        this.f76953d = i16 + 1;
        if (i16 == 0) {
            return e7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
