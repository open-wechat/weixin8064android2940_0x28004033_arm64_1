package com.tencent.mm.pluginsdk.model.app;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f178675d = 0;

    public g2(h2 h2Var, f2 f2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f178675d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f178675d;
        this.f178675d = i16 + 1;
        if (i16 == 0) {
            return z2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
