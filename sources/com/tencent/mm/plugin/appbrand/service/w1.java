package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.plugin.appbrand.app.a9;
import com.tencent.mm.plugin.appbrand.app.d9;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class w1 implements Iterator {

    /* renamed from: d */
    public int f83638d = 0;

    public w1(x1 x1Var, v1 v1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83638d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83638d;
        this.f83638d = i16 + 1;
        if (i16 == 0) {
            return d9.INSTANCE;
        }
        if (i16 == 1) {
            return a9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
