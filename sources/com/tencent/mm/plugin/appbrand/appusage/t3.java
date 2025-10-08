package com.tencent.mm.plugin.appbrand.appusage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f72163d = 0;

    public t3(u3 u3Var, s3 s3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f72163d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f72163d;
        this.f72163d = i16 + 1;
        if (i16 == 0) {
            return o.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
