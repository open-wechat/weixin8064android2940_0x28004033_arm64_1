package com.tencent.mm.feature.emoji.api;

import com.tencent.mm.feature.emoji.ta;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class q4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62329d = 0;

    public q4(r4 r4Var, p4 p4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62329d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62329d;
        this.f62329d = i16 + 1;
        if (i16 == 0) {
            return ta.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
