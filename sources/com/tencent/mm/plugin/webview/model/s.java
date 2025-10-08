package com.tencent.mm.plugin.webview.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f173033d = 0;

    public s(t tVar, r rVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f173033d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f173033d;
        this.f173033d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.webview.luggage.b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
