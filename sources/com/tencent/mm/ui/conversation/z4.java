package com.tencent.mm.ui.conversation;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f195352d = 0;

    public z4(a5 a5Var, y4 y4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f195352d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f195352d;
        this.f195352d = i16 + 1;
        if (i16 == 0) {
            return c2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
