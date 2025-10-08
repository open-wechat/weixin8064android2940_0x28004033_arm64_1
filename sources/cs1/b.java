package cs1;

import java.util.Collection;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes14.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Collection f205714a = new Vector();

    public void a(Object obj, Object obj2, a aVar) {
        if (obj == null || aVar == null) {
            return;
        }
        Collection collection = f205714a;
        Iterator it = ((Vector) collection).iterator();
        if (it != null) {
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if (cVar != null && cVar.get() == 0) {
                    it.remove();
                    cVar.f205715a.a(cVar.f205716b);
                }
            }
        }
        Iterator it5 = ((Vector) collection).iterator();
        if (it5 != null) {
            while (it5.hasNext()) {
                c cVar2 = (c) it5.next();
                if (cVar2 != null && cVar2.get() == obj) {
                    return;
                }
            }
        }
        ((Vector) collection).add(new c(obj, obj2, aVar));
    }
}
