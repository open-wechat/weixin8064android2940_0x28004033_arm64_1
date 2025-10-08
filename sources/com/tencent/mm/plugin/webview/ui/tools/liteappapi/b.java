package com.tencent.mm.plugin.webview.ui.tools.liteappapi;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f175611d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f175611d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f175611d;
        this.f175611d = i16 + 1;
        if (i16 == 0) {
            return k.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
