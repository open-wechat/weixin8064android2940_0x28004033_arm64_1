package com.tencent.mm.pluginsdk.ui.span;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f180734d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f180734d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f180734d;
        this.f180734d = i16 + 1;
        if (i16 == 0) {
            return ww.b1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
