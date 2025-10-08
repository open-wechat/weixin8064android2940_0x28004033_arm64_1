package com.tencent.mm.ui.chatting;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f9 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f188541d = 0;

    public f9(g9 g9Var, e9 e9Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f188541d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f188541d;
        this.f188541d = i16 + 1;
        if (i16 == 0) {
            return cc.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
