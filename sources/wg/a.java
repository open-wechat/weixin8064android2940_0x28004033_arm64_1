package wg;

import dh.t0;
import yg.e3;

/* loaded from: classes11.dex */
public abstract class a {
    public static e3 a(Class cls) {
        u uVar;
        if (!pg.d.c() || (uVar = (u) pg.d.d().a(u.class)) == null) {
            return null;
        }
        return uVar.f391888h.i(cls);
    }

    public static void b(Class cls, t0 t0Var) {
        u uVar;
        e3 e3VarI;
        if (!pg.d.c() || (uVar = (u) pg.d.d().a(u.class)) == null || (e3VarI = uVar.f391888h.i(cls)) == null) {
            return;
        }
        t0Var.accept(e3VarI);
    }
}
