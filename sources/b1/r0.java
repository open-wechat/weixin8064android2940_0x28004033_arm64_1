package b1;

/* loaded from: classes6.dex */
public abstract class r0 {
    public static void a(t0 t0Var, Object obj, di5.l lVar, Object obj2, di5.q content, int i16, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i16 & 1) != 0) {
            obj = null;
        }
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        if ((i16 & 4) != 0) {
            obj2 = null;
        }
        z0 z0Var = (z0) t0Var;
        z0Var.getClass();
        kotlin.jvm.internal.o.g(content, "content");
        z0Var.f10867a.a(1, new j(obj != null ? new v0(obj) : null, lVar != null ? new w0(lVar) : z0Var.f10869c, new x0(obj2), q1.i.c(776471267, true, new y0(content))));
        if (lVar != null) {
            z0Var.f10868b = true;
        }
    }

    public static /* synthetic */ void b(t0 t0Var, int i16, di5.l lVar, di5.p pVar, di5.l lVar2, di5.r rVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        di5.l lVar3 = (i17 & 2) != 0 ? null : lVar;
        di5.p pVar2 = (i17 & 4) != 0 ? null : pVar;
        if ((i17 & 8) != 0) {
            lVar2 = s0.f10813d;
        }
        ((z0) t0Var).a(i16, lVar3, pVar2, lVar2, rVar);
    }
}
