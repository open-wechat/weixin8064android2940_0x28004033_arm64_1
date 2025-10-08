package com.tencent.mm.plugin.magicbrush;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f139163d = 0;

    public b3(c3 c3Var, a3 a3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f139163d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f139163d;
        this.f139163d = i16 + 1;
        if (i16 == 0) {
            return j6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
