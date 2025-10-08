package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class na implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f81081d = 0;

    public na(oa oaVar, ma maVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f81081d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f81081d;
        this.f81081d = i16 + 1;
        if (i16 == 0) {
            return l0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
