package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f177060d = 0;

    public g0(h0 h0Var, f0 f0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f177060d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f177060d;
        this.f177060d = i16 + 1;
        if (i16 == 0) {
            return xb0.u2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
