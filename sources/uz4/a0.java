package uz4;

import bv4.n0;
import java.util.Map;
import ph5.c1;
import yc2.s1;

/* loaded from: classes2.dex */
public final class a0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f377167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f377168b;

    public a0(kotlin.jvm.internal.f0 f0Var, String str) {
        this.f377167a = f0Var;
        this.f377168b = str;
    }

    @Override // tq1.a
    public final Map b(String str) {
        long j16;
        oh5.l[] lVarArr = new oh5.l[6];
        String strYa = ((by1.g) ((iw1.f0) n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", strYa);
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        lVarArr[1] = new oh5.l("finder_context_id", fx1.b.c());
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        lVarArr[2] = new oh5.l("finder_tab_context_id", fx1.b.d());
        if (this.f377167a.f292775d == 1) {
            ((n40.n) ((o40.j) n0.c(o40.j.class))).getClass();
            s1 s1Var = s1.f434493e;
            j16 = 1;
        } else {
            ((n40.n) ((o40.j) n0.c(o40.j.class))).getClass();
            s1 s1Var2 = s1.f434493e;
            j16 = 2;
        }
        lVarArr[3] = new oh5.l("live_enter_status", Long.valueOf(j16));
        lVarArr[4] = new oh5.l("share_username", "");
        lVarArr[5] = new oh5.l("live_notice_type", Integer.valueOf(this.f377168b.length() == 0 ? 1 : 0));
        return c1.j(lVarArr);
    }
}
