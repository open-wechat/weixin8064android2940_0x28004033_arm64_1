package com.google.protobuf;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes11.dex */
public class a8 implements Set {

    /* renamed from: d, reason: collision with root package name */
    public final z8 f26485d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f26486e;

    public a8(z8 z8Var, Set set) {
        this.f26485d = z8Var;
        this.f26486e = set;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        ((d8) this.f26485d).c();
        return this.f26486e.add(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        ((d8) this.f26485d).c();
        return this.f26486e.addAll(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        ((d8) this.f26485d).c();
        this.f26486e.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f26486e.contains(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f26486e.containsAll(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        return this.f26486e.equals(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.f26486e.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f26486e.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new z7(this.f26485d, this.f26486e.iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        ((d8) this.f26485d).c();
        return this.f26486e.remove(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        ((d8) this.f26485d).c();
        return this.f26486e.removeAll(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        ((d8) this.f26485d).c();
        return this.f26486e.retainAll(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.f26486e.size();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return this.f26486e.toArray();
    }

    public String toString() {
        return this.f26486e.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.f26486e.toArray(objArr);
    }
}
