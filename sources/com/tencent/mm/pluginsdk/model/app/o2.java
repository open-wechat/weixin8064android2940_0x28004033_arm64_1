package com.tencent.mm.pluginsdk.model.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f178758d = 0;

    public o2(p2 p2Var, n2 n2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f178758d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f178758d;
        this.f178758d = i16 + 1;
        if (i16 == 0) {
            return es.v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
