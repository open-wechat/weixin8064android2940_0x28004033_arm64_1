package com.tencent.mm.plugin.finder.live.view;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f109812d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f109812d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f109812d;
        this.f109812d = i16 + 1;
        if (i16 == 0) {
            return p8.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
