package com.tencent.mm.modelimage;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f67091d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f67091d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f67091d;
        this.f67091d = i16 + 1;
        if (i16 == 0) {
            return y1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
