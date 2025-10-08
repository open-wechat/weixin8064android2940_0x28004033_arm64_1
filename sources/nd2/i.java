package nd2;

import com.tencent.mm.vfs.w6;
import md2.j4;
import wq4.f7;
import wq4.kw1;
import wq4.qw2;
import x52.nl;

/* loaded from: classes3.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final void a(kw1 kw1Var) {
        qw2 qw2Var;
        qw2 qw2Var2;
        if (kw1Var != null && j4.f304079a.E()) {
            nl nlVar = nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) nl.f420516o1).getValue()).p()).intValue() == 1) {
                String string = kw1Var.getString(0);
                String string2 = kw1Var.getString(4);
                f7 f7Var = (f7) kw1Var.getCustom(6);
                String string3 = (f7Var == null || (qw2Var2 = (qw2) f7Var.getCustom(0)) == null) ? null : qw2Var2.getString(0);
                f7 f7Var2 = (f7) kw1Var.getCustom(7);
                String string4 = (f7Var2 == null || (qw2Var = (qw2) f7Var2.getCustom(0)) == null) ? null : qw2Var.getString(0);
                pe2.d dVar = pe2.d.f326752a;
                w6.h(((cy0.m) dVar.c()).g(string));
                w6.h(((cy0.m) dVar.c()).g(string2));
                bv4.m mVarC = bv4.n0.c(rw.u.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                w6.h(rw.w.B5(rw.u.e5((rw.u) mVarC, null, 1, null), string3, null, 2, null));
                bv4.m mVarC2 = bv4.n0.c(rw.u.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                w6.h(rw.w.B5(rw.u.e5((rw.u) mVarC2, null, 1, null), string4, null, 2, null));
                com.tencent.mm.sdk.platformtools.m2.j("FinderGiftFundingDebug", "checkClearResource content", null);
            }
        }
    }
}
