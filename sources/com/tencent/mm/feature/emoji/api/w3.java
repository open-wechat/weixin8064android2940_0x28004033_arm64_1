package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62354d = 0;

    public w3(x3 x3Var, v3 v3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62354d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62354d;
        this.f62354d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.a4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
