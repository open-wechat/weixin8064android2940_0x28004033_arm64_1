package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes.dex */
public class th implements s53.f0 {

    /* renamed from: a */
    public final /* synthetic */ SettingsModifyNameUI f152038a;

    public th(SettingsModifyNameUI settingsModifyNameUI) {
        this.f152038a = settingsModifyNameUI;
    }

    @Override // s53.f0
    public void a(int i16, String str, String str2) {
        SettingsModifyNameUI settingsModifyNameUI = this.f152038a;
        if (i16 != 0 && str2 != null) {
            tw4.e1.r(settingsModifyNameUI, str2, str);
            if (settingsModifyNameUI.f151152f != null) {
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).p(settingsModifyNameUI.f151152f);
            }
        } else if (i16 == 0 && settingsModifyNameUI.f151153g) {
            rg0.j1.u().d().w(4, settingsModifyNameUI.f151151e.getText().toString());
            ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().h(7);
            settingsModifyNameUI.finish();
            com.tencent.mm.plugin.report.service.c1.e(4, 1);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = settingsModifyNameUI.f151154h;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
