package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes15.dex */
public final class pp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.c4 f151918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidTestEnvironmentUI f151919e;

    public pp(com.tencent.mm.ui.widget.dialog.c4 c4Var, SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI) {
        this.f151918d = c4Var;
        this.f151919e = settingsHearingAidTestEnvironmentUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f151918d.dismiss();
        boolean zB = lp3.t.f299149a.b();
        SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI = this.f151919e;
        if (zB) {
            SettingsHearingAidTestEnvironmentUI.K6(settingsHearingAidTestEnvironmentUI);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsHearingAidTestEnvironmentUI.getContext());
        r1Var.a(false);
        r1Var.g(settingsHearingAidTestEnvironmentUI.getString(R.string.nwt));
        r1Var.n(settingsHearingAidTestEnvironmentUI.getContext().getString(R.string.jgd));
        r1Var.j(settingsHearingAidTestEnvironmentUI.getContext().getString(R.string.f46319sg));
        r1Var.b(new op(settingsHearingAidTestEnvironmentUI));
        r1Var.o();
    }
}
