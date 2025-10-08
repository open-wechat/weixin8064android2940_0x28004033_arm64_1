package com.google.protobuf;

import java.util.Iterator;

/* loaded from: classes11.dex */
public class z7 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final z8 f27419d;

    /* renamed from: e, reason: collision with root package name */
    public final Iterator f27420e;

    public z7(z8 z8Var, Iterator it) {
        this.f27419d = z8Var;
        this.f27420e = it;
    }

    public boolean equals(Object obj) {
        return this.f27420e.equals(obj);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f27420e.hasNext();
    }

    public int hashCode() {
        return this.f27420e.hashCode();
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.f27420e.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        ((d8) this.f27419d).c();
        this.f27420e.remove();
    }

    public String toString() {
        return this.f27420e.toString();
    }
}
