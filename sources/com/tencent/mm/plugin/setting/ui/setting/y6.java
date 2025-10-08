package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Dialog;

/* loaded from: classes6.dex */
public class y6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f152217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z6 f152218e;

    public y6(z6 z6Var, int i16) {
        this.f152218e = z6Var;
        this.f152217d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        z6 z6Var = this.f152218e;
        ((Dialog) z6Var.f152255d.getTag()).dismiss();
        rg0.j1.u().d().w(327686, Integer.valueOf(this.f152217d));
        rg0.j1.u().d().i(true);
        SettingsAboutSystemUI settingsAboutSystemUI = z6Var.f152257f;
        int i16 = SettingsAboutSystemUI.f150887n;
        settingsAboutSystemUI.S6();
    }
}
