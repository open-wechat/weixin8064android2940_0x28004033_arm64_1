package xj2;

import org.json.JSONException;

/* loaded from: classes3.dex */
public final class u0 {
    public u0(kotlin.jvm.internal.i iVar) {
    }

    public final k1 a() {
        if (k1.f424160s == null) {
            synchronized (this) {
                if (k1.f424160s == null) {
                    k1.f424160s = new k1();
                }
            }
        }
        k1 k1Var = k1.f424160s;
        kotlin.jvm.internal.o.d(k1Var);
        return k1Var;
    }

    public final boolean b() throws JSONException {
        dk2.j jVar;
        if (k1.f424160s == null) {
            return false;
        }
        k1 k1Var = k1.f424160s;
        if (k1Var == null) {
            return true;
        }
        k1 k1Var2 = k1.f424160s;
        k1Var.l(1, (k1Var2 == null || (jVar = (dk2.j) k1Var2.e(dk2.j.class)) == null) ? 0L : jVar.B3(), true);
        return true;
    }
}
