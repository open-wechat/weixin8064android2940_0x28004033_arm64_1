package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Dialog;

/* loaded from: classes7.dex */
public class gk implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ hk f151615d;

    public gk(hk hkVar) {
        this.f151615d = hkVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        hk hkVar = this.f151615d;
        ((Dialog) hkVar.f151644d.getTag()).dismiss();
        SettingsPrivacyUI settingsPrivacyUI = hkVar.f151645e;
        int i16 = SettingsPrivacyUI.f151203x;
        settingsPrivacyUI.O6();
    }
}
