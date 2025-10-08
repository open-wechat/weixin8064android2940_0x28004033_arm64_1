package com.tencent.mm.plugin.webview.model;

import java.util.Iterator;

/* loaded from: classes.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f172969d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f172969d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f172969d;
        this.f172969d = i16 + 1;
        if (i16 == 0) {
            return d0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
