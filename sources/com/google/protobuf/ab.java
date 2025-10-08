package com.google.protobuf;

import java.util.ListIterator;

/* loaded from: classes11.dex */
public class ab implements ListIterator {

    /* renamed from: d */
    public final ListIterator f26488d;

    public ab(cb cbVar, int i16) {
        this.f26488d = cbVar.f26605d.listIterator(i16);
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f26488d.hasNext();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f26488d.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        return (String) this.f26488d.next();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f26488d.nextIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return (String) this.f26488d.previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f26488d.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
