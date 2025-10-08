package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class j6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f151695d = null;

    /* renamed from: e */
    public com.tencent.mm.sdk.platformtools.e4 f151696e = null;

    /* renamed from: f */
    public final /* synthetic */ SettingsAboutMicroMsgUI f151697f;

    public j6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI) {
        this.f151697f = settingsAboutMicroMsgUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((com.tencent.mm.plugin.expt.pageflow.l) ((iw1.n0) bv4.n0.c(iw1.n0.class))).ga();
        rg0.j1.i();
        boolean zU = rg0.j1.b().u();
        SettingsAboutMicroMsgUI settingsAboutMicroMsgUI = this.f151697f;
        if (!zU) {
            SettingsAboutMicroMsgUI.M6(settingsAboutMicroMsgUI);
            return;
        }
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        g6 g6Var = new g6(this);
        this.f151695d = g6Var;
        s1VarD.a(281, g6Var);
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        String str = "";
        com.tencent.mm.modelsimple.n1 n1Var = new com.tencent.mm.modelsimple.n1(2, 0, 0, "");
        rg0.j1.d().g(n1Var);
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(new h6(this, n1Var), false);
        this.f151696e = e4Var;
        e4Var.c(5000L, 5000L);
        com.tencent.mm.plugin.appbrand.service.v4 v4Var = (com.tencent.mm.plugin.appbrand.service.v4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.v4.class);
        String string = settingsAboutMicroMsgUI.getString(R.string.l7z);
        ((com.tencent.mm.modelsimple.t) v4Var).getClass();
        if (!com.tencent.mm.sdk.platformtools.x8.K0((q53.i.M() == null || q53.i.M().f333353y == null) ? "" : q53.i.M().f333353y)) {
            StringBuilder sb6 = new StringBuilder();
            if (q53.i.M() != null && q53.i.M().f333353y != null) {
                str = q53.i.M().f333353y;
            }
            sb6.append(str);
            sb6.append("...");
            string = sb6.toString();
        }
        settingsAboutMicroMsgUI.f150880q = tw4.e1.P(settingsAboutMicroMsgUI.getContext(), settingsAboutMicroMsgUI.getString(R.string.yv), string, true, true, new i6(this, n1Var));
    }
}
