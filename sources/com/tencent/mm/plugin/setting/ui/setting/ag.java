package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import wq4.cj0;

/* loaded from: classes9.dex */
public class ag implements lp3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsManageFindOtherServiceUI f151387a;

    public ag(SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI) {
        this.f151387a = settingsManageFindOtherServiceUI;
    }

    @Override // lp3.u
    public void a(Context context, boolean z16, cj0 cj0Var) {
        SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI = this.f151387a;
        if (cj0Var == null || !z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "doSave. response = no", null);
            settingsManageFindOtherServiceUI.finish();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "doSave. response = yes", null);
            settingsManageFindOtherServiceUI.f151123u.postDelayed(new bg(settingsManageFindOtherServiceUI), 1000L);
        }
    }
}
