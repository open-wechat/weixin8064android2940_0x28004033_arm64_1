package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.autogen.mmdata.rpt.CareModeSwitchStruct;

/* loaded from: classes7.dex */
public class q9 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ boolean f151928a;

    /* renamed from: b */
    public final /* synthetic */ r9 f151929b;

    public q9(r9 r9Var, boolean z16) {
        this.f151929b = r9Var;
        this.f151928a = z16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_SETTING_CARE_MODE_LISTEN_BOOLEAN;
            boolean z17 = this.f151928a;
            r2VarD.x(y2Var, Boolean.valueOf(z17));
            js4.d.o();
            CareModeSwitchStruct careModeSwitchStruct = new CareModeSwitchStruct();
            careModeSwitchStruct.f52861d = z17 ? 3L : 4L;
            careModeSwitchStruct.k();
            r9 r9Var = this.f151929b;
            SettingsCareModeIntro.M6(r9Var.f151967a);
            SettingsCareModeIntro.K6(r9Var.f151967a);
        }
    }
}
