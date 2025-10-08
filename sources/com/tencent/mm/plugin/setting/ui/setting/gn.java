package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class gn implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ SettingsUI f151618d;

    public gn(SettingsUI settingsUI) {
        this.f151618d = settingsUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        com.tencent.mm.sdk.platformtools.x3.h(new fn(this, n1Var, i17, i16));
    }
}
