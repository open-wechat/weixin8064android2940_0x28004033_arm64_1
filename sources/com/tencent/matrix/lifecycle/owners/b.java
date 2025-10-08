package com.tencent.matrix.lifecycle.owners;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes11.dex */
public class b extends ArrayList {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f34121d;

    /* renamed from: e, reason: collision with root package name */
    public final a f34122e;

    public b(ArrayList arrayList, a aVar) {
        this.f34121d = arrayList;
        this.f34122e = aVar;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        boolean zAdd = this.f34121d.add(obj);
        try {
            ((l) this.f34122e).a(obj);
        } catch (Throwable th6) {
            vi.j.d("Matrix.ArrayListProxy", th6, "", new Object[0]);
        }
        return zAdd;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        boolean zAddAll = this.f34121d.addAll(collection);
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((l) this.f34122e).a(it.next());
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.ArrayListProxy", th6, "", new Object[0]);
        }
        return zAddAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f34121d.clear();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f34121d.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean containsAll(Collection collection) {
        return this.f34121d.containsAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object get(int i16) {
        return this.f34121d.get(i16);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        return this.f34121d.indexOf(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f34121d.isEmpty();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return this.f34121d.iterator();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        return this.f34121d.lastIndexOf(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return this.f34121d.listIterator();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        boolean zRemove = this.f34121d.remove(obj);
        try {
            ((l) this.f34122e).b(obj);
        } catch (Throwable th6) {
            vi.j.d("Matrix.ArrayListProxy", th6, "", new Object[0]);
        }
        return zRemove;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        boolean zRemoveAll = this.f34121d.removeAll(collection);
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((l) this.f34122e).b(it.next());
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.ArrayListProxy", th6, "", new Object[0]);
        }
        return zRemoveAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        return this.f34121d.retainAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        return this.f34121d.set(i16, obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f34121d.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public List subList(int i16, int i17) {
        return this.f34121d.subList(i16, i17);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return this.f34121d.toArray();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i16) {
        return this.f34121d.listIterator(i16);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        return this.f34121d.toArray(objArr);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        this.f34121d.add(i16, obj);
        try {
            ((l) this.f34122e).a(obj);
        } catch (Throwable th6) {
            vi.j.d("Matrix.ArrayListProxy", th6, "", new Object[0]);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        Object objRemove = this.f34121d.remove(i16);
        try {
            ((l) this.f34122e).b(objRemove);
        } catch (Throwable th6) {
            vi.j.d("Matrix.ArrayListProxy", th6, "", new Object[0]);
        }
        return objRemove;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i16, Collection collection) {
        boolean zAddAll = this.f34121d.addAll(i16, collection);
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((l) this.f34122e).a(it.next());
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.ArrayListProxy", th6, "", new Object[0]);
        }
        return zAddAll;
    }
}
