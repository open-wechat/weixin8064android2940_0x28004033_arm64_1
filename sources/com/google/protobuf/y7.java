package com.google.protobuf;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class y7 implements Collection {

    /* renamed from: d, reason: collision with root package name */
    public final z8 f27356d;

    /* renamed from: e, reason: collision with root package name */
    public final Collection f27357e;

    public y7(z8 z8Var, Collection collection) {
        this.f27356d = z8Var;
        this.f27357e = collection;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public void clear() {
        ((d8) this.f27356d).c();
        this.f27357e.clear();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.f27357e.contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f27357e.containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return this.f27357e.equals(obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f27357e.hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f27357e.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new z7(this.f27356d, this.f27357e.iterator());
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        ((d8) this.f27356d).c();
        return this.f27357e.remove(obj);
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        ((d8) this.f27356d).c();
        return this.f27357e.removeAll(collection);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        ((d8) this.f27356d).c();
        return this.f27357e.retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return this.f27357e.size();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return this.f27357e.toArray();
    }

    public String toString() {
        return this.f27357e.toString();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.f27357e.toArray(objArr);
    }
}
