package com.tencent.mm.modelavatar;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f66337d = 0;

    public e0(f0 f0Var, d0 d0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f66337d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f66337d;
        this.f66337d = i16 + 1;
        if (i16 == 0) {
            return d1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
