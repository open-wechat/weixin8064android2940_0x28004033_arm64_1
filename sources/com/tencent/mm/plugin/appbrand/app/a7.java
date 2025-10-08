package com.tencent.mm.plugin.appbrand.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a7 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f70679d = 0;

    public a7(b7 b7Var, z6 z6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f70679d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f70679d;
        this.f70679d = i16 + 1;
        if (i16 == 0) {
            return ha.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
