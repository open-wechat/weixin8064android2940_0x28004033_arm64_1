package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;
import com.tencent.mm.ui.base.preference.HeadImgNewPreference;

/* loaded from: classes9.dex */
public class zj implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f152272d;

    /* renamed from: e */
    public final /* synthetic */ SettingsPersonalInfoUI f152273e;

    public zj(SettingsPersonalInfoUI settingsPersonalInfoUI, Bitmap bitmap) {
        this.f152273e = settingsPersonalInfoUI;
        this.f152272d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        rg0.j1.a();
        nt0.w1.s();
        if (rg0.j1.a()) {
            Bitmap bitmap = this.f152272d;
            if (bitmap != null) {
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                PreviewHdHeadImg.K6(bitmap, com.tencent.mm.modelavatar.b1.da().f(nt0.w1.s() + ".last", true, false));
            }
            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
            String strS = nt0.w1.s();
            ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
            nt0.l8.f314322c.b(com.tencent.mm.modelavatar.g.c(strS, false, true));
        }
        int i16 = SettingsPersonalInfoUI.f151194i;
        SettingsPersonalInfoUI settingsPersonalInfoUI = this.f152273e;
        HeadImgNewPreference headImgNewPreference = (HeadImgNewPreference) ((com.tencent.mm.ui.base.preference.h0) settingsPersonalInfoUI.f151195f).h("settings_change_avatar");
        headImgNewPreference.T(nt0.w1.s());
        headImgNewPreference.R = new vj(settingsPersonalInfoUI);
        if (settingsPersonalInfoUI.f151196g) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 4, 4);
        }
    }
}
