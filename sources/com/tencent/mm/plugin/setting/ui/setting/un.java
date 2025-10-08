package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class un implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ SettingsUI f152080d;

    public un(SettingsUI settingsUI) {
        this.f152080d = settingsUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        com.tencent.mm.sdk.platformtools.x3.h(new tn(this, n1Var, i17, i16));
    }
}
