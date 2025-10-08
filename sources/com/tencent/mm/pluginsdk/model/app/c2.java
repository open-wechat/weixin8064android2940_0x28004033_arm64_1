package com.tencent.mm.pluginsdk.model.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f178619d = 0;

    public c2(d2 d2Var, b2 b2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f178619d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f178619d;
        this.f178619d = i16 + 1;
        if (i16 == 0) {
            return w2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
