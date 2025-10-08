package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class l6 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ SettingsAboutMicroMsgUI f151771d;

    public l6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI) {
        this.f151771d = settingsAboutMicroMsgUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        com.tencent.mm.sdk.platformtools.x3.h(new k6(this, n1Var, i17, i16));
    }
}
