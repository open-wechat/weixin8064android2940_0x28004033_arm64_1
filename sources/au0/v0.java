package au0;

import com.tencent.mm.modelbase.n1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import rg0.j1;

/* loaded from: classes10.dex */
public final class v0 extends Vector {

    /* renamed from: d, reason: collision with root package name */
    public final List f9258d = new ArrayList();

    @Override // java.util.Vector, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public synchronized boolean add(Object obj) {
        boolean zAdd;
        zAdd = super.add(obj);
        if (zAdd) {
            d(obj, super.size() - 1);
        }
        return zAdd;
    }

    @Override // java.util.Vector, java.util.AbstractCollection, java.util.Collection, java.util.List
    public synchronized boolean addAll(Collection elements) {
        boolean zAddAll;
        kotlin.jvm.internal.o.g(elements, "elements");
        int size = super.size();
        zAddAll = super.addAll(elements);
        if (zAddAll) {
            Iterator it = elements.iterator();
            while (it.hasNext()) {
                int i16 = size + 1;
                d(it.next(), size);
                size = i16;
            }
        }
        return zAddAll;
    }

    @Override // java.util.Vector
    public synchronized void addElement(Object obj) {
        super.addElement(obj);
        d(obj, super.size() - 1);
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        super.clear();
    }

    public final void d(Object obj, int i16) {
        Iterator it = ((ArrayList) this.f9258d).iterator();
        while (it.hasNext()) {
            u uVar = (u) ((u0) it.next());
            uVar.getClass();
            n1 element = (n1) obj;
            kotlin.jvm.internal.o.g(element, "element");
            int size = super.size();
            x xVar = x.f9260a;
            if (size >= j1.d().f66671f) {
                xVar.b();
            }
            uVar.b(element);
        }
    }

    public final void e(Object obj, int i16) {
        Iterator it = ((ArrayList) this.f9258d).iterator();
        while (it.hasNext()) {
            u uVar = (u) ((u0) it.next());
            uVar.getClass();
            n1 element = (n1) obj;
            kotlin.jvm.internal.o.g(element, "element");
            int size = super.size();
            x xVar = x.f9260a;
            if (size < j1.d().f66671f) {
                xVar.b();
            }
            uVar.a(element);
        }
    }

    public final void g(Object obj, Object obj2, int i16) {
        Iterator it = this.f9258d.iterator();
        while (it.hasNext()) {
            u uVar = (u) ((u0) it.next());
            uVar.getClass();
            n1 oldElement = (n1) obj;
            n1 newElement = (n1) obj2;
            kotlin.jvm.internal.o.g(oldElement, "oldElement");
            kotlin.jvm.internal.o.g(newElement, "newElement");
            uVar.b(newElement);
            uVar.a(oldElement);
        }
    }

    public final void h(Collection removes) {
        Iterator it = ((ArrayList) this.f9258d).iterator();
        while (it.hasNext()) {
            u uVar = (u) ((u0) it.next());
            uVar.getClass();
            kotlin.jvm.internal.o.g(removes, "removes");
            int size = super.size();
            x xVar = x.f9260a;
            if (size < j1.d().f66671f) {
                xVar.b();
            }
            Iterator it5 = removes.iterator();
            while (it5.hasNext()) {
                uVar.a((n1) it5.next());
            }
        }
    }

    @Override // java.util.Vector
    public synchronized void insertElementAt(Object obj, int i16) {
        super.insertElementAt(obj, i16);
        d(obj, i16);
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.List
    public final Object remove(int i16) {
        Object objRemove;
        synchronized (this) {
            objRemove = super.remove(i16);
            e(objRemove, i16);
        }
        return objRemove;
    }

    @Override // java.util.Vector, java.util.AbstractCollection, java.util.Collection, java.util.List
    public synchronized boolean removeAll(Collection elements) {
        boolean zRemoveAll;
        kotlin.jvm.internal.o.g(elements, "elements");
        ArrayList<oh5.l> arrayList = new ArrayList();
        for (Object obj : elements) {
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                arrayList.add(new oh5.l(obj, Integer.valueOf(iIndexOf)));
            }
        }
        zRemoveAll = super.removeAll(elements);
        if (zRemoveAll) {
            for (oh5.l lVar : arrayList) {
                e(lVar.f319907d, ((Number) lVar.f319908e).intValue());
            }
        }
        return zRemoveAll;
    }

    @Override // java.util.Vector
    public synchronized void removeAllElements() {
        List listQ0 = ph5.n0.Q0(this);
        super.removeAllElements();
        h(listQ0);
    }

    @Override // java.util.Vector
    public synchronized boolean removeElement(Object obj) {
        return super.removeElement(obj);
    }

    @Override // java.util.Vector
    public synchronized void removeElementAt(int i16) {
        Object obj = get(i16);
        super.removeElementAt(i16);
        e(obj, i16);
    }

    @Override // java.util.Vector, java.util.AbstractCollection, java.util.Collection, java.util.List
    public synchronized boolean retainAll(Collection elements) {
        boolean zRetainAll;
        kotlin.jvm.internal.o.g(elements, "elements");
        ArrayList<oh5.l> arrayList = new ArrayList();
        int size = super.size();
        for (int i16 = 0; i16 < size; i16++) {
            Object obj = get(i16);
            if (!elements.contains(obj)) {
                arrayList.add(new oh5.l(obj, Integer.valueOf(i16)));
            }
        }
        zRetainAll = super.retainAll(elements);
        if (zRetainAll) {
            for (oh5.l lVar : arrayList) {
                e(lVar.f319907d, ((Number) lVar.f319908e).intValue());
            }
        }
        return zRetainAll;
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.List
    public synchronized Object set(int i16, Object obj) {
        Object obj2;
        obj2 = super.set(i16, obj);
        g(obj2, obj, i16);
        return obj2;
    }

    @Override // java.util.Vector
    public synchronized void setElementAt(Object obj, int i16) {
        Object obj2 = get(i16);
        super.setElementAt(obj, i16);
        g(obj2, obj, i16);
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        super.add(i16, obj);
    }

    @Override // java.util.Vector, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.List
    public synchronized boolean addAll(int i16, Collection elements) {
        boolean zAddAll;
        kotlin.jvm.internal.o.g(elements, "elements");
        zAddAll = super.addAll(i16, elements);
        if (zAddAll) {
            Iterator it = elements.iterator();
            while (it.hasNext()) {
                int i17 = i16 + 1;
                d(it.next(), i16);
                i16 = i17;
            }
        }
        return zAddAll;
    }
}
