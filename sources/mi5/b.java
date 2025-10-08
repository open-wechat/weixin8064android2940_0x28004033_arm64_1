package mi5;

import java.util.Iterator;
import java.util.List;
import ki5.e;
import ki5.v;
import ki5.w;
import ki5.x;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import ni5.a4;
import ni5.w3;
import ni5.y3;
import ph5.n0;
import ti5.g;
import ti5.h;
import ti5.j;

/* loaded from: classes11.dex */
public abstract class b {
    /* JADX WARN: Multi-variable type inference failed */
    public static final ki5.d a(e eVar) {
        g gVar;
        o.g(eVar, "<this>");
        if (eVar instanceof ki5.d) {
            return (ki5.d) eVar;
        }
        if (!(eVar instanceof x)) {
            throw new a4("Cannot calculate JVM erasure for type: " + eVar);
        }
        v vVar = y3.f311821g[0];
        Object objInvoke = ((y3) ((x) eVar)).f311823e.invoke();
        o.f(objInvoke, "getValue(...)");
        List list = (List) objInvoke;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            w wVar = (w) next;
            o.e(wVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            j jVarI = ((w3) wVar).f311800d.w0().i();
            gVar = jVarI instanceof g ? (g) jVarI : null;
            if ((gVar == null || gVar.j() == h.f364885e || gVar.j() == h.f364888h) ? false : true) {
                gVar = next;
                break;
            }
        }
        w wVar2 = (w) gVar;
        if (wVar2 == null) {
            wVar2 = (w) n0.X(list);
        }
        return wVar2 != null ? b(wVar2) : i0.a(Object.class);
    }

    public static final ki5.d b(w wVar) {
        ki5.d dVarA;
        o.g(wVar, "<this>");
        e eVarI = ((w3) wVar).i();
        if (eVarI != null && (dVarA = a(eVarI)) != null) {
            return dVarA;
        }
        throw new a4("Cannot calculate JVM erasure for type: " + wVar);
    }
}
