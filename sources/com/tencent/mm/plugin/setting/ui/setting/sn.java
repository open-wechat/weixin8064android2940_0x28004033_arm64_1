package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class sn implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ SettingsUI f152019d;

    public sn(SettingsUI settingsUI) {
        this.f152019d = settingsUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String strS = nt0.w1.s();
        nt0.wb wbVar = nt0.wb.f314525c;
        if (wbVar.c(strS)) {
            wbVar.i(strS, "last_logout_no_pwd_ticket", "");
        }
        com.tencent.mm.sdk.platformtools.x3.h(new rn(this));
    }
}
