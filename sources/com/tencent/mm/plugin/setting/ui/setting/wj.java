package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;

/* loaded from: classes6.dex */
public class wj implements i90.t0 {

    /* renamed from: a */
    public final /* synthetic */ SettingsPersonalInfoUI f152164a;

    public wj(SettingsPersonalInfoUI settingsPersonalInfoUI) {
        this.f152164a = settingsPersonalInfoUI;
    }

    @Override // i90.t0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPersonalInfoUI", "changeSwitchWechatForStatus2CommonTips onCancalBtn.", null);
    }

    @Override // i90.t0
    public void onSuccess() throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsPersonalInfoUI", "changeSwitchWechatForStatus2CommonTips onPositionBtn. ConfigStorageLogic.getExtStatus2FromUserInfo() = " + nt0.w1.j(), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21650, 0);
        Intent intent = new Intent();
        intent.putExtra("launch_from_webview", false);
        intent.putExtra("isWecoinAuth", true);
        oq4.l.k(this.f152164a.getContext(), "wallet", ".wecoin.ui.WeCoinRechargeView", intent, true);
    }
}
