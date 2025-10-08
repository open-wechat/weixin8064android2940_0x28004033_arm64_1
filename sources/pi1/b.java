package pi1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import oi1.h;
import wq4.fz2;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Map f327461a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public int f327462b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f327463c;

    /* renamed from: d, reason: collision with root package name */
    public String f327464d;

    public final fz2 a(String eventId) {
        o.g(eventId, "eventId");
        a aVar = (a) ((LinkedHashMap) this.f327461a).get(Integer.valueOf(this.f327462b));
        if (aVar == null) {
            return null;
        }
        int iB = h.f319958a.b(eventId);
        Iterator it = aVar.f327460b.iterator();
        o.f(it, "iterator(...)");
        while (it.hasNext()) {
            fz2 fz2Var = (fz2) it.next();
            if (fz2Var.f399518m == iB) {
                return fz2Var;
            }
        }
        return null;
    }

    public final fz2 b() {
        a aVar = (a) ((LinkedHashMap) this.f327461a).get(Integer.valueOf(this.f327462b));
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }
}
