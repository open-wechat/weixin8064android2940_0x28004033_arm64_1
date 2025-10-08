package com.tencent.mm.ui.conversation;

import tq4.lf;
import wq4.c96;

/* loaded from: classes9.dex */
public class b6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c96 f194580d;

    /* renamed from: e */
    public final /* synthetic */ q5 f194581e;

    public b6(q5 q5Var, c96 c96Var) {
        this.f194581e = q5Var;
        this.f194580d = c96Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c96 c96Var;
        boolean z16;
        boolean zSa = ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Sa(this.f194580d);
        if (zSa) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "checkTinkerBoostInstall, isApkHasUpdateIndialogInfo = %s.", Boolean.valueOf(zSa));
            return;
        }
        String strA = qp4.o1.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "checkTinkerBoostInstall, oldApkMd5 = %s.", strA);
        c96 c96Var2 = this.f194580d;
        if ((c96Var2 == null || !c96Var2.f396248h.equalsIgnoreCase(strA)) && ((c96Var = this.f194580d) == null || c96Var.f396257t != 4)) {
            return;
        }
        q5 q5Var = this.f194581e;
        int i16 = this.f194580d.f396257t;
        q5Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "isPatch = %s", Boolean.valueOf(i16 == 2 || i16 == 3 || i16 == 4));
        c96 c96Var3 = this.f194580d;
        if (c96Var3.f396258u == 0 && c96Var3.f396259v == 0 && c96Var3.f396260w == 0) {
            c96Var3.f396258u = 1;
            c96Var3.f396259v = 1;
        }
        if (com.tencent.mm.vfs.w6.k(c96Var3.f396245e) && yj.b.a(this.f194580d.f396245e)) {
            z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_update_patch_dialog_can_show_flag, 0) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "showUpdateDilaog = %s, currentVersion = %s, dialogInfo.isShowDialog = %s, dialogInfo.isShowNotification = %s.", Boolean.valueOf(z16), Integer.valueOf(lf.f366626g), Integer.valueOf(this.f194580d.f396260w), Integer.valueOf(this.f194580d.f396258u));
            ((rd5.t0) rd5.t0.f344539d).B(new x5(this, z16));
            return;
        }
        String strValueOf = String.valueOf(this.f194580d.f396255r);
        z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_upgrade_allow_no_alpha_version_install, 1) == 1;
        ((du.a) ((eu.g0) bv4.n0.c(eu.g0.class))).getClass();
        boolean zB = ly2.c.b(strValueOf);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "checkTinkerBoostInstall, isAlphaVersion = %s, isForceAllowNoAlphaVersionInstall = %s.", Boolean.valueOf(zB), Boolean.valueOf(z16));
        if (zB || !z16) {
            ((ma4.e) bv4.n0.c(ma4.e.class)).getClass();
            ((rd5.t0) rd5.t0.f344539d).B(new a6(this));
        }
    }
}
