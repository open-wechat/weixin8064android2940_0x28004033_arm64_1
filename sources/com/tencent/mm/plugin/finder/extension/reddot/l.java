package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f99899d = 0;

    public l(m mVar, k kVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f99899d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f99899d;
        this.f99899d = i16 + 1;
        if (i16 == 0) {
            return i3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
