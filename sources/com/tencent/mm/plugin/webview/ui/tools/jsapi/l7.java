package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class l7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n7 f175141d;

    public l7(n7 n7Var) {
        this.f175141d = n7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n7 n7Var = this.f175141d;
        oq4.l.h(n7Var.f175186e.f175432d, "setting", ".ui.setting.SettingsAboutSystemUI");
        n7Var.f175186e.j5(n7Var.f175185d, "nfcCheckState:nfc_wechat_setting_off", null);
    }
}
