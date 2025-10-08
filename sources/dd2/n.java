package dd2;

import java.util.HashMap;
import rg0.j1;
import xu4.a0;

/* loaded from: classes7.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final void a() {
        synchronized (this) {
            try {
                if (v.f210269h == null) {
                    v.f210269h = new a0();
                    String str = j1.u().h() + "FinderLiveTipsBar001.db";
                    HashMap map = new HashMap();
                    map.put(-1082358007, new m(this));
                    a0 a0Var = v.f210269h;
                    kotlin.jvm.internal.o.d(a0Var);
                    if (!a0Var.x(str, map, true, true)) {
                        ah0.z.a(np2.b.f313277b, "FinderLiveTipsBarStorage_CreateDBFailed", false, null, null, false, false, null, 124, null);
                    }
                }
                a0 a0Var2 = v.f210269h;
                if (a0Var2 != null && v.f210270i == null) {
                    v vVar = new v(a0Var2, null);
                    v.f210268g.addAll(v.x0(vVar));
                    v.f210270i = vVar;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }
}
