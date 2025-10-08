package com.tencent.mm.plugin.wallet_core.id_verify;

import wq4.l6;
import wq4.lm;
import wq4.q75;

/* loaded from: classes7.dex */
public final class d0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RealnameVerifySelectGuardianUI f169336a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f169337b;

    public d0(RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI, String str) {
        this.f169336a = realnameVerifySelectGuardianUI;
        this.f169337b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        q75 q75Var = (q75) fVar.f66523d;
        RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI = this.f169336a;
        if (i16 == 0 && i17 == 0 && q75Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealnameVerifySelectGuardianUI", "VerifyGuardianResponse resp retcode: " + q75Var.f408087d, null);
            if (q75Var.f408087d != 0) {
                RealnameVerifySelectGuardianUI.q7(realnameVerifySelectGuardianUI, q75Var.f408088e);
            } else {
                l6 l6Var = q75Var.f408090g;
                if (l6Var != null) {
                    RealnameVerifySelectGuardianUI.p7(realnameVerifySelectGuardianUI, l6Var);
                } else {
                    lm lmVar = q75Var.f408089f;
                    if (lmVar != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealnameVerifySelectGuardianUI", "will send bubble msg: " + lmVar.f404211d + ", " + lmVar.f404216i, null);
                        x xVar = RealnameVerifySelectGuardianUI.F;
                        realnameVerifySelectGuardianUI.getClass();
                        String weapp_username = lmVar.f404216i;
                        kotlin.jvm.internal.o.f(weapp_username, "weapp_username");
                        boolean z16 = false;
                        if (!wk5.i0.l(weapp_username, "@app", false)) {
                            lmVar.f404216i += "@app";
                        }
                        rn0.q qVar = new rn0.q();
                        qVar.f347423f = lmVar.f404211d;
                        qVar.f347427g = lmVar.f404212e;
                        qVar.f347435i = 44;
                        qVar.f347454m2 = 1;
                        qVar.f347430g2 = lmVar.f404216i;
                        qVar.f347426f2 = lmVar.f404217m;
                        qVar.f347438i2 = 2;
                        String str = lmVar.f404215h;
                        if (str != null) {
                            if (!(str.length() > 0)) {
                                str = null;
                            }
                            if (str != null) {
                                qVar.f347499y = str;
                            }
                        }
                        String str2 = lmVar.f404213f;
                        if (str2 != null) {
                            if (!(str2.length() > 0)) {
                                str2 = null;
                            }
                            if (str2 != null) {
                                qVar.f347470q2 = str2;
                            }
                        }
                        String str3 = lmVar.f404214g;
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
                        qVar.f347462o2 = 1;
                        String str4 = this.f169337b;
                        j0 j0Var = new j0(qVar, str4, realnameVerifySelectGuardianUI, lmVar);
                        String str5 = lmVar.f404215h;
                        if (str5 != null) {
                            if (str5.length() > 0) {
                                z16 = true;
                            }
                        }
                        if (z16) {
                            String icon_url = lmVar.f404215h;
                            kotlin.jvm.internal.o.f(icon_url, "icon_url");
                            g0 g0Var = new g0(j0Var);
                            c0 c0Var = realnameVerifySelectGuardianUI.E;
                            c0Var.getClass();
                            ah0.v.J(null, new b0(c0Var, icon_url, g0Var));
                        } else {
                            j0Var.invoke(null);
                        }
                        RealnameVerifySelectGuardianUI.o7(realnameVerifySelectGuardianUI, q75Var.f408091h, str4);
                    }
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RealnameVerifySelectGuardianUI", "VerifyGuardianResponse error: " + i16 + ", " + i17, null);
            RealnameVerifySelectGuardianUI.q7(realnameVerifySelectGuardianUI, fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
