package com.tencent.mm.plugin.zero;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f178403d = 0;

    public a0(b0 b0Var, z zVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f178403d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f178403d;
        this.f178403d = i16 + 1;
        if (i16 == 0) {
            return a1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
