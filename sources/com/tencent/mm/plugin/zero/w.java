package com.tencent.mm.plugin.zero;

import java.util.Iterator;
import ur.p1;

/* loaded from: classes5.dex */
public class w implements Iterator {

    /* renamed from: d */
    public int f178471d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f178471d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f178471d;
        this.f178471d = i16 + 1;
        if (i16 == 0) {
            return p1.INSTANCE;
        }
        if (i16 == 1) {
            return ur.j1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
