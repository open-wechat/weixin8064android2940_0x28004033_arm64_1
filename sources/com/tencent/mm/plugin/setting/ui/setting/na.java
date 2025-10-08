package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes.dex */
public class na implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ SettingsCreateAliasUI f151846d;

    public na(SettingsCreateAliasUI settingsCreateAliasUI) {
        this.f151846d = settingsCreateAliasUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        rg0.j1.d().s(255, this.f151846d.f150983q);
        com.tencent.mm.sdk.platformtools.x3.h(new ma(this, n1Var, i17, i16));
    }
}
