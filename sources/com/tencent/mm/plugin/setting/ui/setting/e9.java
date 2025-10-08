package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class e9 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f151525d;

    public e9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f151525d = settingsCareModeIntro;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        this.f151525d.f150957p.setCheck(true);
        HashMap map = new HashMap();
        map.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, 1);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("care_mode_quite_mode_close_confirm", "view_clk", map, 29254);
    }
}
