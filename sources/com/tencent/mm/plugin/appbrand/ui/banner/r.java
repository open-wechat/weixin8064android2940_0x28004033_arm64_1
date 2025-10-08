package com.tencent.mm.plugin.appbrand.ui.banner;

import java.util.Iterator;
import zr.h6;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f84379d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f84379d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f84379d;
        this.f84379d = i16 + 1;
        if (i16 == 0) {
            return h6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
