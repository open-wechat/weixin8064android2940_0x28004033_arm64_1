package com.tencent.mm.feature.emoji.api;

import com.tencent.mm.feature.emoji.xa;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class c5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62261d = 0;

    public c5(d5 d5Var, b5 b5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62261d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62261d;
        this.f62261d = i16 + 1;
        if (i16 == 0) {
            return xa.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
