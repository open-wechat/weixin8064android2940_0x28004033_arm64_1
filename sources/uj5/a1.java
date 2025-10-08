package uj5;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes11.dex */
public class a1 extends AbstractList implements RandomAccess, c0 {

    /* renamed from: d, reason: collision with root package name */
    public final c0 f373439d;

    public a1(c0 c0Var) {
        this.f373439d = c0Var;
    }

    @Override // uj5.c0
    public c0 b() {
        return this;
    }

    @Override // uj5.c0
    public List c() {
        return this.f373439d.c();
    }

    @Override // uj5.c0
    public g f(int i16) {
        return this.f373439d.f(i16);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        return (String) this.f373439d.get(i16);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new z0(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i16) {
        return new y0(this, i16);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f373439d.size();
    }

    @Override // uj5.c0
    public void t(g gVar) {
        throw new UnsupportedOperationException();
    }
}
