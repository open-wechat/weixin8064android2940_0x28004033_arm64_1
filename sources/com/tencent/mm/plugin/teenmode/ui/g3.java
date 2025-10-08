package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.view.View;

/* loaded from: classes7.dex */
public final class g3 extends m44.m1 {

    /* renamed from: e */
    public final /* synthetic */ SettingsSysTeenModeIntro f163108e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(SettingsSysTeenModeIntro settingsSysTeenModeIntro) {
        super(1, null);
        this.f163108e = settingsSysTeenModeIntro;
    }

    @Override // m44.m1
    public void a(View widget) {
        kotlin.jvm.internal.o.g(widget, "widget");
        int i16 = SettingsSysTeenModeIntro.f162932t;
        SettingsSysTeenModeIntro settingsSysTeenModeIntro = this.f163108e;
        settingsSysTeenModeIntro.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/2n2Z0Mw68qnx3PT9");
        oq4.l.j(settingsSysTeenModeIntro, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
