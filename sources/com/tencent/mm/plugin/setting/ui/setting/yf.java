package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import wq4.cj0;

/* loaded from: classes9.dex */
public class yf implements lp3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zf f152237a;

    public yf(zf zfVar) {
        this.f152237a = zfVar;
    }

    @Override // lp3.u
    public void a(Context context, boolean z16, cj0 cj0Var) {
        zf zfVar = this.f152237a;
        if (cj0Var == null || !z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "doSave. response = no", null);
            zfVar.f152269d.finish();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "doSave. response = yes", null);
            SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI = zfVar.f152269d;
            settingsManageFindOtherServiceUI.f151123u.postDelayed(new bg(settingsManageFindOtherServiceUI), 1000L);
        }
    }
}
