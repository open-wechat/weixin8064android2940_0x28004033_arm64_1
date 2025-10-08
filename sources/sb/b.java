package sb;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import tb.j0;

/* loaded from: classes11.dex */
public abstract class b {
    public static boolean a(Set set, Collection collection) {
        boolean zContains;
        collection.getClass();
        if (collection instanceof j0) {
            collection = ((j0) collection).B();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= set.remove(it.next());
            }
            return zRemove;
        }
        Iterator it5 = set.iterator();
        Collection collection2 = collection;
        boolean z16 = false;
        while (it5.hasNext()) {
            try {
                zContains = collection2.contains(it5.next());
            } catch (ClassCastException | NullPointerException unused) {
                zContains = false;
            }
            if (zContains) {
                it5.remove();
                z16 = true;
            }
        }
        return z16;
    }
}
