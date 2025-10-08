package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class c9 implements tw4.p4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f151444a;

    public c9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f151444a = settingsCareModeIntro;
    }

    @Override // tw4.p4
    public void a(tw4.h4 h4Var, View view) {
        if (h4Var.f367654g == this.f151444a.D) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, "care_mode_quite_mode_close_confirm");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, 8, 29254);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(view, TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, 0);
        }
    }
}
