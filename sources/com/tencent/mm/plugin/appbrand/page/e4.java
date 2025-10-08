package com.tencent.mm.plugin.appbrand.page;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes8.dex */
public class e4 implements Iterator {

    /* renamed from: d */
    public final ListIterator f81504d;

    public e4(g3 g3Var, List list) {
        this.f81504d = list.listIterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f81504d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return (u2) this.f81504d.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
