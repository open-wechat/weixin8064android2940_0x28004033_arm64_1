package tb;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class m extends AbstractCollection {

    /* renamed from: d */
    public final Object f362928d;

    /* renamed from: e */
    public Collection f362929e;

    /* renamed from: f */
    public final m f362930f;

    /* renamed from: g */
    public final Collection f362931g;

    /* renamed from: h */
    public final /* synthetic */ r f362932h;

    public m(r rVar, Object obj, Collection collection, m mVar) {
        this.f362932h = rVar;
        this.f362928d = obj;
        this.f362929e = collection;
        this.f362930f = mVar;
        this.f362931g = mVar == null ? null : mVar.f362929e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        e();
        boolean zIsEmpty = this.f362929e.isEmpty();
        boolean zAdd = this.f362929e.add(obj);
        if (zAdd) {
            this.f362932h.f362938h++;
            if (zIsEmpty) {
                d();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f362929e.addAll(collection);
        if (zAddAll) {
            this.f362932h.f362938h += this.f362929e.size() - size;
            if (size == 0) {
                d();
            }
        }
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f362929e.clear();
        this.f362932h.f362938h -= size;
        g();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        e();
        return this.f362929e.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean containsAll(Collection collection) {
        e();
        return this.f362929e.containsAll(collection);
    }

    public final void d() {
        m mVar = this.f362930f;
        if (mVar != null) {
            mVar.d();
        } else {
            this.f362932h.f362937g.put(this.f362928d, this.f362929e);
        }
    }

    public final void e() {
        Collection collection;
        m mVar = this.f362930f;
        if (mVar != null) {
            mVar.e();
            if (mVar.f362929e != this.f362931g) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f362929e.isEmpty() || (collection = (Collection) this.f362932h.f362937g.get(this.f362928d)) == null) {
                return;
            }
            this.f362929e = collection;
        }
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        e();
        return this.f362929e.equals(obj);
    }

    public final void g() {
        m mVar = this.f362930f;
        if (mVar != null) {
            mVar.g();
        } else if (this.f362929e.isEmpty()) {
            this.f362932h.f362937g.remove(this.f362928d);
        }
    }

    @Override // java.util.Collection
    public int hashCode() {
        e();
        return this.f362929e.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        e();
        return new l(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        e();
        boolean zRemove = this.f362929e.remove(obj);
        if (zRemove) {
            r rVar = this.f362932h;
            rVar.f362938h--;
            g();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f362929e.removeAll(collection);
        if (zRemoveAll) {
            this.f362932h.f362938h += this.f362929e.size() - size;
            g();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f362929e.retainAll(collection);
        if (zRetainAll) {
            this.f362932h.f362938h += this.f362929e.size() - size;
            g();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        e();
        return this.f362929e.size();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        e();
        return this.f362929e.toString();
    }
}
