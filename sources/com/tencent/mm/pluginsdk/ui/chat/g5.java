package com.tencent.mm.pluginsdk.ui.chat;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f180020d = 0;

    public g5(h5 h5Var, f5 f5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f180020d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f180020d;
        this.f180020d = i16 + 1;
        if (i16 == 0) {
            return gz.k.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
