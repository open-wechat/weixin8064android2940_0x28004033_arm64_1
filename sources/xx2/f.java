package xx2;

import di5.l;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes7.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f428216a = new LinkedList();

    public final b a(l lVar) {
        b bVar;
        synchronized (this.f428216a) {
            Iterator it = this.f428216a.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    bVar = null;
                    break;
                }
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                bVar = (b) next;
                if (((Boolean) lVar.invoke(bVar)).booleanValue()) {
                    break;
                }
                i16 = i17;
            }
            if (i16 == -1 || bVar == null) {
                return null;
            }
            this.f428216a.remove(i16);
            this.f428216a.addLast(bVar);
            return bVar;
        }
    }

    public final void b(b map) {
        o.g(map, "map");
        synchronized (this.f428216a) {
            this.f428216a.addLast(map);
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("cache:");
        LinkedList linkedList = this.f428216a;
        sb6.append(linkedList.size());
        sb6.append(" - ");
        sb6.append(linkedList);
        return sb6.toString();
    }
}
