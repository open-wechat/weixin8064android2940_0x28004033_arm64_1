package wi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.d0;

/* loaded from: classes4.dex */
public abstract class c extends CopyOnWriteArrayList {
    public abstract Object d(Object obj);

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public int indexOf(Object obj) {
        int iIndexOf = super.indexOf(obj);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        Iterator it = iterator();
        int i16 = 0;
        while (it.hasNext()) {
            int i17 = i16 + 1;
            if (o.b(d(it.next()), obj)) {
                return i16;
            }
            i16 = i17;
        }
        return iIndexOf;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public int lastIndexOf(Object obj) {
        int iLastIndexOf = super.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return iLastIndexOf;
        }
        for (int iH = c0.h(this); -1 < iH; iH--) {
            if (o.b(d(get(iH)), obj)) {
                return iH;
            }
        }
        return iLastIndexOf;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove = super.remove(obj);
        if (!zRemove) {
            Iterator it = iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (o.b(d(next), obj)) {
                    return super.remove(next);
                }
            }
        }
        return zRemove;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public Object[] toArray() {
        ArrayList arrayList = new ArrayList(d0.q(this, 10));
        for (Object obj : this) {
            Object objD = d(obj);
            if (objD != null) {
                obj = objD;
            }
            arrayList.add(obj);
        }
        return arrayList.toArray(new Object[0]);
    }
}
