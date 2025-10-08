package com.tencent.mm.feature.emoji.api;

import com.tencent.mm.feature.emoji.ma;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class i4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f62291d = 0;

    public i4(j4 j4Var, h4 h4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f62291d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f62291d;
        this.f62291d = i16 + 1;
        if (i16 == 0) {
            return ma.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
