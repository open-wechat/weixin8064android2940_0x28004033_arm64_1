package com.tencent.mm.feature.emoji.api;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62348d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62348d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62348d;
        this.f62348d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.emoji.a0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
