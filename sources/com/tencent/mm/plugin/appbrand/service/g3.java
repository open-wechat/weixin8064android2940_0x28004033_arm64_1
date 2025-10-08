package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.plugin.appbrand.launching.rc;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class g3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f83506d = 0;

    public g3(h3 h3Var, f3 f3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83506d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f83506d;
        this.f83506d = i16 + 1;
        if (i16 == 0) {
            return rc.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
