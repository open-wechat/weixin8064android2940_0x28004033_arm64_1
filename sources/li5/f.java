package li5;

import java.util.ArrayList;
import java.util.Collection;
import ki5.s;
import ki5.v;
import kotlin.jvm.internal.o;
import ni5.f1;
import ni5.k0;
import ni5.k1;
import ph5.b0;

/* loaded from: classes11.dex */
public abstract class f {
    public static final Collection a(ki5.d dVar) {
        o.g(dVar, "<this>");
        Collection collectionE = dVar.e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionE) {
            if (obj instanceof ki5.g) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final Collection b(ki5.d dVar) {
        o.g(dVar, "<this>");
        f1 f1Var = (f1) ((k1) dVar).f311701f.getValue();
        f1Var.getClass();
        v vVar = f1.f311652o[14];
        Object objInvoke = f1Var.f311662l.invoke();
        o.f(objInvoke, "getValue(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Collection) objInvoke) {
            k0 k0Var = (k0) obj;
            boolean z16 = false;
            if ((!(k0Var.l().a0() != null)) && (k0Var instanceof s)) {
                z16 = true;
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final boolean c(ki5.d dVar, ki5.d base) {
        o.g(dVar, "<this>");
        o.g(base, "base");
        if (!o.b(dVar, base)) {
            Boolean boolD = tk5.h.d(b0.c(dVar), new c(d.f298322e), new e(base));
            o.f(boolD, "ifAny(...)");
            if (!boolD.booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
