package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FcmUnRegisterEvent;

/* loaded from: classes9.dex */
public class an implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151393d;

    public an(SettingsUI settingsUI) {
        this.f151393d = settingsUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((com.tencent.mm.plugin.expt.pageflow.l) ((iw1.n0) bv4.n0.c(iw1.n0.class))).ga();
        SettingsUI settingsUI = this.f151393d;
        CheckBox checkBox = settingsUI.f151346z;
        if (checkBox != null && checkBox.isChecked()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "push notify mode exit", null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(99L, 143L, 1L, false);
            g0Var.c(11545, 6);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "reprot: MM_LightPushCloseWechat == OP_CloseConfirmWithNotify", null);
            com.tencent.mm.sdk.platformtools.r4 r4Var = (com.tencent.mm.sdk.platformtools.r4) com.tencent.mm.network.u2.j();
            r4Var.getClass();
            r4Var.putBoolean("is_in_notify_mode", true);
            settingsUI.O6(false);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "normally exit", null);
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.idkeyStat(99L, 144L, 1L, false);
        g0Var2.c(11545, 7);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "reprot: MM_LightPushCloseWechat == OP_CloseConfirmWithoutNotify", null);
        if (rg0.j1.d() != null && rg0.j1.d().f66669d != null) {
            rg0.j1.d().f66669d.x(false);
        }
        new FcmUnRegisterEvent().e();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SettingsUI", "dklogout User EXIT Now uin:%d", Integer.valueOf(rg0.j1.b().h()));
        if (!rg0.j1.b().u() || nt0.w1.y()) {
            settingsUI.b7();
            return;
        }
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        cn cnVar = new cn(settingsUI);
        settingsUI.B = cnVar;
        s1VarD.a(281, cnVar);
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.n1 n1Var = new com.tencent.mm.modelsimple.n1(2, 0, 0, "");
        rg0.j1.d().g(n1Var);
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(new dn(settingsUI, n1Var), false);
        settingsUI.A = e4Var;
        e4Var.c(5000L, 5000L);
        settingsUI.f151330g = tw4.e1.P(settingsUI.getContext(), settingsUI.getString(R.string.f46545yv), settingsUI.getString(R.string.l7z), true, true, new en(settingsUI, n1Var));
    }
}
