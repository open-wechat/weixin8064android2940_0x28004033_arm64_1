package ns0;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f313974a = new LinkedList();

    public final int a() {
        Object obj;
        Iterator it = this.f313974a.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int i16 = ((g) next).f313969b;
                do {
                    Object next2 = it.next();
                    int i17 = ((g) next2).f313969b;
                    if (i16 < i17) {
                        next = next2;
                        i16 = i17;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        g gVar = (g) obj;
        if (gVar != null) {
            return gVar.f313969b;
        }
        return 0;
    }

    public final boolean b() {
        int iA = a();
        t tVar = t.f313988a;
        return iA == t.f313989b;
    }
}
