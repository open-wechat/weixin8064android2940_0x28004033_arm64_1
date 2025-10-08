package com.google.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes14.dex */
public abstract class r implements Iterator {
    @Override // java.util.Iterator
    public Object next() {
        q qVar = (q) this;
        int i16 = qVar.f27033d;
        if (i16 >= qVar.f27034e) {
            throw new NoSuchElementException();
        }
        qVar.f27033d = i16 + 1;
        return Byte.valueOf(qVar.f27035f.l(i16));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
