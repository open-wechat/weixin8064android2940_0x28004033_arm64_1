package com.google.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes11.dex */
public class cb extends AbstractList implements g7, RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public final g7 f26605d;

    public cb(g7 g7Var) {
        this.f26605d = g7Var;
    }

    @Override // com.google.protobuf.g7
    public g7 b() {
        return this;
    }

    @Override // com.google.protobuf.g7
    public List c() {
        return this.f26605d.c();
    }

    @Override // com.google.protobuf.g7
    public y f(int i16) {
        return this.f26605d.f(i16);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        return (String) this.f26605d.get(i16);
    }

    @Override // com.google.protobuf.g7
    public Object getRaw(int i16) {
        return this.f26605d.getRaw(i16);
    }

    @Override // com.google.protobuf.g7
    public void i(y yVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new bb(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i16) {
        return new ab(this, i16);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26605d.size();
    }
}
