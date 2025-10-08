package com.tencent.mm.plugin.webview.model;

import java.util.Iterator;

/* loaded from: classes.dex */
public class w implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f173089d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f173089d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f173089d;
        this.f173089d = i16 + 1;
        if (i16 == 0) {
            return r4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
