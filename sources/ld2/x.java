package ld2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/* loaded from: classes3.dex */
public class x extends ArrayList {

    /* renamed from: d, reason: collision with root package name */
    public final List f297841d = new ArrayList();

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        boolean zAdd = super.add(obj);
        if (zAdd) {
            d();
        }
        return zAdd;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        boolean zAddAll = super.addAll(collection);
        if (zAddAll) {
            d();
        }
        return zAddAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (isEmpty()) {
            return;
        }
        super.clear();
        d();
    }

    public final void d() {
        int size = size();
        Iterator it = ((ArrayList) this.f297841d).iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(Integer.valueOf(size));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        Object objRemove = super.remove(i16);
        d();
        return objRemove;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        boolean zRemoveAll = super.removeAll(collection);
        if (zRemoveAll) {
            d();
        }
        return zRemoveAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i16, int i17) {
        if (i16 != i17) {
            super.removeRange(i16, i17);
            d();
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        boolean zRetainAll = super.retainAll(collection);
        if (zRetainAll) {
            d();
        }
        return zRetainAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        super.add(i16, obj);
        d();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i16, Collection collection) {
        boolean zAddAll = super.addAll(i16, collection);
        if (zAddAll) {
            d();
        }
        return zAddAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        boolean zRemove = super.remove(obj);
        if (zRemove) {
            d();
        }
        return zRemove;
    }
}
