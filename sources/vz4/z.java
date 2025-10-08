package vz4;

import com.tencent.mm.storage.i8;
import nt0.kc;

/* loaded from: classes7.dex */
public final class z {
    public z(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(z zVar, i8 i8Var, rn0.q qVar, com.tencent.mm.pluginsdk.model.app.d dVar) {
        zVar.getClass();
        if (!(qVar != null && qVar.f347435i == 74) || ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Fa(i8Var, dVar) == 2 || kc.a() - i8Var.getCreateTime() <= 432000000) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(hs.y.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        hs.y.sf((hs.y) mVarC, i8Var, null, 2, false, 8, null);
        ((rd5.t0) rd5.t0.f344539d).g(new w(i8Var));
    }
}
