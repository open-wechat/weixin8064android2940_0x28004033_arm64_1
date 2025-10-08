package com.tencent.mm.ui;

import com.tencent.mm.R;
import wq4.ij3;

/* loaded from: classes7.dex */
public class a1 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandNotifySettingsUI f185522d;

    public a1(AppBrandNotifySettingsUI appBrandNotifySettingsUI) {
        this.f185522d = appBrandNotifySettingsUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        AppBrandNotifySettingsUI appBrandNotifySettingsUI = this.f185522d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = appBrandNotifySettingsUI.f184986g;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            tw4.u7.makeText(appBrandNotifySettingsUI, R.string.hcs, 0).show();
            return 0;
        }
        ij3 ij3Var = (ij3) oVar.f66621b.f66604a;
        if (ij3Var.f401639e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandNotifySettingsUI", "wxa_msg_config_list not exist", null);
            return 0;
        }
        appBrandNotifySettingsUI.runOnUiThread(new z0(this, ij3Var));
        return 0;
    }
}
