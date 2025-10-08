package ef0;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final List f220815a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public final List f220816b = new LinkedList();

    public e(b bVar) {
    }

    public boolean a(a aVar) {
        if (b(aVar)) {
            return false;
        }
        synchronized (this.f220815a) {
            ((LinkedList) this.f220815a).add(new d(aVar));
            synchronized (this) {
                Iterator it = this.f220816b.iterator();
                if (it.hasNext()) {
                    s.e.a(it.next());
                    throw null;
                }
            }
        }
        return true;
    }

    public boolean b(a aVar) {
        a aVar2;
        if (aVar == null) {
            return false;
        }
        synchronized (this.f220815a) {
            for (d dVar : this.f220815a) {
                if (dVar != null && (aVar2 = (a) dVar.get()) != null && aVar.equals(aVar2)) {
                    return true;
                }
            }
            return false;
        }
    }

    public boolean c(a aVar) {
        boolean zRemove;
        if (aVar == null) {
            return false;
        }
        synchronized (this.f220815a) {
            zRemove = ((LinkedList) this.f220815a).remove(new d(aVar));
            synchronized (this) {
                Iterator it = this.f220816b.iterator();
                if (it.hasNext()) {
                    s.e.a(it.next());
                    throw null;
                }
            }
        }
        return zRemove;
    }
}
