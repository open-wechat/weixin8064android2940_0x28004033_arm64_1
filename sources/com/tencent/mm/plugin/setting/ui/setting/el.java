package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Dialog;

/* loaded from: classes7.dex */
public class el implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fl f151537d;

    public el(fl flVar) {
        this.f151537d = flVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        fl flVar = this.f151537d;
        ((Dialog) flVar.f151575d.getTag()).dismiss();
        SettingsSnsPrivacyUI settingsSnsPrivacyUI = flVar.f151576e;
        int i16 = SettingsSnsPrivacyUI.f151258v;
        settingsSnsPrivacyUI.N6();
    }
}
