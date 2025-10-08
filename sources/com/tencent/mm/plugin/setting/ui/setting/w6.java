package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Dialog;

/* loaded from: classes9.dex */
public class w6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x6 f152149d;

    public w6(x6 x6Var) {
        this.f152149d = x6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x6 x6Var = this.f152149d;
        ((Dialog) x6Var.f152179d.getTag()).dismiss();
        SettingsAboutSystemUI settingsAboutSystemUI = x6Var.f152180e;
        int i16 = SettingsAboutSystemUI.f150887n;
        settingsAboutSystemUI.R6();
    }
}
