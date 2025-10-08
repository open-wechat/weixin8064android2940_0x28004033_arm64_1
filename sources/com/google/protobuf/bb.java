package com.google.protobuf;

import java.util.Iterator;

/* loaded from: classes11.dex */
public class bb implements Iterator {

    /* renamed from: d */
    public final Iterator f26552d;

    public bb(cb cbVar) {
        this.f26552d = cbVar.f26605d.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f26552d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return (String) this.f26552d.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
