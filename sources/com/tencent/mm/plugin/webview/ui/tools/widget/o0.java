package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f177307d = 0;

    public o0(p0 p0Var, n0 n0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f177307d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f177307d;
        this.f177307d = i16 + 1;
        if (i16 == 0) {
            return xb0.x2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
