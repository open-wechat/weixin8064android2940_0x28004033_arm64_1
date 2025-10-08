package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f72106d = 0;

    public l5(m5 m5Var, k5 k5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72106d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72106d;
        this.f72106d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.taskbar.ui.s2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
