package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.CareModeSwitchStruct;

/* loaded from: classes7.dex */
public class r9 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f151967a;

    public r9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f151967a = settingsCareModeIntro;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        boolean zG = js4.d.g();
        SettingsCareModeIntro settingsCareModeIntro = this.f151967a;
        if (!zG && !js4.d.e() && !js4.d.c() && !z16) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsCareModeIntro.getContext());
            r1Var.g(settingsCareModeIntro.getContext().getResources().getString(R.string.f48772ij4));
            r1Var.a(true);
            r1Var.c(new p9(this), new q9(this, z16));
            r1Var.o();
            return;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_CARE_MODE_LISTEN_BOOLEAN, Boolean.valueOf(z16));
        js4.d.o();
        CareModeSwitchStruct careModeSwitchStruct = new CareModeSwitchStruct();
        careModeSwitchStruct.f52861d = z16 ? 3L : 4L;
        careModeSwitchStruct.k();
        SettingsCareModeIntro.M6(settingsCareModeIntro);
    }
}
