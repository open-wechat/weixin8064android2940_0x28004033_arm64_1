package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f72053d = 0;

    public h5(i5 i5Var, g5 g5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72053d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72053d;
        this.f72053d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.taskbar.ui.d.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
