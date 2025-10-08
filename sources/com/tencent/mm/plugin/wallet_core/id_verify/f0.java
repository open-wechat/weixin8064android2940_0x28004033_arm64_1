package com.tencent.mm.plugin.wallet_core.id_verify;

import wq4.ax3;
import wq4.l6;
import wq4.mk6;

/* loaded from: classes7.dex */
public final class f0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RealnameVerifySelectGuardianUI f169352a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f169353b;

    public f0(RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI, String str) {
        this.f169352a = realnameVerifySelectGuardianUI;
        this.f169353b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        mk6 mk6Var = (mk6) fVar.f66523d;
        RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI = this.f169352a;
        if (i16 == 0 && i17 == 0 && mk6Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealnameVerifySelectGuardianUI", "verifyParent resp retcode: " + mk6Var.f404989d, null);
            if (mk6Var.f404989d != 0) {
                RealnameVerifySelectGuardianUI.q7(realnameVerifySelectGuardianUI, mk6Var.f404990e);
            } else {
                l6 l6Var = mk6Var.f404992g;
                if (l6Var != null) {
                    RealnameVerifySelectGuardianUI.p7(realnameVerifySelectGuardianUI, l6Var);
                } else {
                    ax3 ax3Var = mk6Var.f404991f;
                    if (ax3Var != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealnameVerifySelectGuardianUI", "will send liteapp bubble msg: " + ax3Var.f395153d + ", " + ax3Var.f395158i, null);
                        x xVar = RealnameVerifySelectGuardianUI.F;
                        realnameVerifySelectGuardianUI.getClass();
                        rn0.q qVar = new rn0.q();
                        qVar.f347423f = ax3Var.f395153d;
                        qVar.f347427g = ax3Var.f395154e;
                        qVar.f347435i = 68;
                        com.tencent.mm.pluginsdk.ui.tools.h0 h0Var = new com.tencent.mm.pluginsdk.ui.tools.h0();
                        h0Var.f181205b = ax3Var.f395158i;
                        h0Var.f181206c = ax3Var.f395159m;
                        h0Var.f181207d = ax3Var.f395160n;
                        qVar.f(h0Var);
                        String str = ax3Var.f395157h;
                        boolean z16 = false;
                        if (str != null) {
                            if (!(str.length() > 0)) {
                                str = null;
                            }
                            if (str != null) {
                                qVar.f347499y = str;
                            }
                        }
                        String str2 = ax3Var.f395155f;
                        if (str2 != null) {
                            if (!(str2.length() > 0)) {
                                str2 = null;
                            }
                            if (str2 != null) {
                                qVar.f347470q2 = str2;
                            }
                        }
                        String str3 = ax3Var.f395156g;
                        if (str3 != null) {
                            if (!(str3.length() > 0)) {
                                str3 = null;
                            }
                            if (str3 != null) {
                                qVar.f347466p2 = str3;
                                qVar.f347491w = str3;
                                qVar.f347487v = "gh_3dfda90e39d6";
                            }
                        }
                        qVar.B2 = 1;
                        String str4 = this.f169353b;
                        l0 l0Var = new l0(qVar, str4, realnameVerifySelectGuardianUI, ax3Var);
                        String str5 = ax3Var.f395157h;
                        if (str5 != null) {
                            if (str5.length() > 0) {
                                z16 = true;
                            }
                        }
                        if (z16) {
                            String icon_url = ax3Var.f395157h;
                            kotlin.jvm.internal.o.f(icon_url, "icon_url");
                            k0 k0Var = new k0(l0Var);
                            c0 c0Var = realnameVerifySelectGuardianUI.E;
                            c0Var.getClass();
                            ah0.v.J(null, new b0(c0Var, icon_url, k0Var));
                        } else {
                            l0Var.invoke(null);
                        }
                        RealnameVerifySelectGuardianUI.o7(realnameVerifySelectGuardianUI, mk6Var.f404993h, str4);
                    }
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RealnameVerifySelectGuardianUI", "verifyParent error: " + i16 + ", " + i17, null);
            RealnameVerifySelectGuardianUI.q7(realnameVerifySelectGuardianUI, fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
