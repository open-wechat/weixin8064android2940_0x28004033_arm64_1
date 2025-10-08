package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70975d = 0;

    public w6(x6 x6Var, v6 v6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70975d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70975d;
        this.f70975d = i16 + 1;
        if (i16 == 0) {
            return fa.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
