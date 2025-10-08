package com.tencent.mm.feature.emoji.api;

import com.tencent.mm.feature.emoji.ra;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class m4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62311d = 0;

    public m4(n4 n4Var, l4 l4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62311d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62311d;
        this.f62311d = i16 + 1;
        if (i16 == 0) {
            return ra.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
