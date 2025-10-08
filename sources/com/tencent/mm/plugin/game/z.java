package com.tencent.mm.plugin.game;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f133525d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f133525d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f133525d;
        this.f133525d = i16 + 1;
        if (i16 == 0) {
            return u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
