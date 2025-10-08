package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class wm implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f152167a;

    public wm(SettingsUI settingsUI) {
        this.f152167a = settingsUI;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "OpenLiteApp fail", null);
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_settings_personal_privacy_list_url, "https://support.weixin.qq.com/cgi-bin/mmsupport-bin/newreadtemplate?t=datalist/personal", true);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strFa)) {
            return;
        }
        LinkedList user_data_list = com.tencent.mm.plugin.report.service.c1.f148820a.d().f415139d;
        kotlin.jvm.internal.o.f(user_data_list, "user_data_list");
        new sl3.g(user_data_list).j().s(com.tencent.mm.plugin.report.service.x0.f148995a);
        Intent intent = new Intent();
        intent.putExtra("showShare", false);
        intent.putExtra("rawUrl", strFa);
        intent.putExtra("show_feedback", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", false);
        oq4.l.j(this.f152167a.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "OpenLiteApp success", null);
    }
}
