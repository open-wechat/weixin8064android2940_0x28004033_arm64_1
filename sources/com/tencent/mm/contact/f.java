package com.tencent.mm.contact;

import java.util.Iterator;
import vz0.p0;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f61770d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f61770d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f61770d;
        this.f61770d = i16 + 1;
        if (i16 == 0) {
            return p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
