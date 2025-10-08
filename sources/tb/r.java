package tb;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes11.dex */
public abstract class r extends u implements Serializable {

    /* renamed from: g */
    public final transient Map f362937g;

    /* renamed from: h */
    public transient int f362938h;

    public r(Map map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.f362937g = map;
    }

    public void b() {
        Map map = this.f362937g;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f362938h = 0;
    }

    public final Collection c(Object obj, Collection collection) {
        if (collection instanceof SortedSet) {
            return new q(this, obj, (SortedSet) collection, null);
        }
        if (collection instanceof Set) {
            return new p(this, obj, (Set) collection);
        }
        if (!(collection instanceof List)) {
            return new m(this, obj, collection, null);
        }
        List list = (List) collection;
        return list instanceof RandomAccess ? new i(this, obj, list, null) : new o(this, obj, list, null);
    }
}
