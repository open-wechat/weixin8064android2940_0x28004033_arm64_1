package tb;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public final class c extends d0 {

    /* renamed from: d */
    public final /* synthetic */ e f362900d;

    public c(e eVar) {
        this.f362900d = eVar;
    }

    @Override // tb.d0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set setEntrySet = this.f362900d.f362905f.entrySet();
        int i16 = w.f362944a;
        setEntrySet.getClass();
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new d(this.f362900d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object objRemove;
        if (!contains(obj)) {
            return false;
        }
        r rVar = this.f362900d.f362906g;
        Object key = ((Map.Entry) obj).getKey();
        Map map = rVar.f362937g;
        int i16 = h0.f362920a;
        map.getClass();
        try {
            objRemove = map.remove(key);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection == null) {
            return true;
        }
        int size = collection.size();
        collection.clear();
        rVar.f362938h -= size;
        return true;
    }
}
