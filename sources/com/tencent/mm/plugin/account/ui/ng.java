package com.tencent.mm.plugin.account.ui;

/* loaded from: classes7.dex */
public class ng implements com.tencent.mm.sdk.platformtools.v3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69723a;

    public ng(RegSetInfoUI regSetInfoUI) {
        this.f69723a = regSetInfoUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(null)) {
            StringBuilder sb6 = new StringBuilder("");
            RegSetInfoUI regSetInfoUI = this.f69723a;
            sb6.append((Object) regSetInfoUI.f69321e.getText());
            if (com.tencent.mm.sdk.platformtools.x8.K0(sb6.toString().trim())) {
                regSetInfoUI.f69321e.setText((CharSequence) null);
            }
        }
        if (eo.i.b()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RegSetInfoUI", "SDcard is not available", null);
        return false;
    }

    public String toString() {
        return super.toString() + "|initView";
    }
}
