package com.tencent.mm.pluginsdk.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f179169d = 0;

    public v0(w0 w0Var, u0 u0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f179169d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f179169d;
        this.f179169d = i16 + 1;
        if (i16 == 0) {
            return p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
