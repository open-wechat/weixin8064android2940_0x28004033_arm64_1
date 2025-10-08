package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.view.View;

/* loaded from: classes7.dex */
public class o3 extends m44.m1 {

    /* renamed from: e */
    public final /* synthetic */ SettingsTeenModeIntro f163188e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(SettingsTeenModeIntro settingsTeenModeIntro, int i16, xp4.l3 l3Var) {
        super(i16, l3Var);
        this.f163188e = settingsTeenModeIntro;
    }

    @Override // m44.m1
    public void a(View view) {
        int i16 = SettingsTeenModeIntro.f162945i;
        SettingsTeenModeIntro settingsTeenModeIntro = this.f163188e;
        settingsTeenModeIntro.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/y1kiXZeyvPMAFbtW");
        oq4.l.j(settingsTeenModeIntro, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
