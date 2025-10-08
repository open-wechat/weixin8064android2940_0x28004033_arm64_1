package com.tencent.mm.plugin.appbrand.backgroundfetch;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f72483d = 0;

    public v0(w0 w0Var, u0 u0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72483d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72483d;
        this.f72483d = i16 + 1;
        if (i16 == 0) {
            return u.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
