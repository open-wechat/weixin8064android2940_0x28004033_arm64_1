package com.tencent.mm.wexnet;

import java.util.Iterator;

/* loaded from: classes.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f200986d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f200986d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f200986d;
        this.f200986d = i16 + 1;
        if (i16 == 0) {
            return t.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
