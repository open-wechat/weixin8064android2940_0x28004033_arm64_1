package com.tencent.mm.modelbase;

import com.tencent.mm.app.g7;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class u implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f66712d = 0;

    public u(v vVar, t tVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f66712d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f66712d;
        this.f66712d = i16 + 1;
        if (i16 == 0) {
            return g7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
