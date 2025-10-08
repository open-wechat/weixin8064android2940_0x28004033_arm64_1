package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import wq4.pw2;

/* loaded from: classes7.dex */
public class t9 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ boolean f152029a;

    /* renamed from: b */
    public final /* synthetic */ u9 f152030b;

    public t9(u9 u9Var, boolean z16) {
        this.f152030b = u9Var;
        this.f152029a = z16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        float f16;
        int i16;
        if (z16) {
            js4.d.k(this.f152029a);
            SettingsCareModeIntro settingsCareModeIntro = this.f152030b.f152062a;
            int i17 = SettingsCareModeIntro.E;
            settingsCareModeIntro.getClass();
            boolean zE = js4.d.e();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsCareModeIntro", "updateLargeFontStatus, lastExtStatus2:" + settingsCareModeIntro.f150954m + " isLargeFont:" + zE, null);
            if (zE) {
                settingsCareModeIntro.f150954m &= -33554433;
            } else {
                settingsCareModeIntro.f150954m |= 33554432;
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(settingsCareModeIntro.f150954m));
            mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", settingsCareModeIntro.f150954m);
            int i18 = zE ? 1 : 2;
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = 90;
            pw2Var.f407715e = i18;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsCareModeIntro", "switch ext change : big font open = " + zE + " item value = " + pw2Var.f407715e + " functionId = " + pw2Var.f407714d, null);
            HashMap map = new HashMap();
            map.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, Integer.valueOf(zE ? 1 : 0));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("care_mode_big_font_switch", "view_clk", map, 29254);
            if (!js4.d.f() && !js4.d.g() && !js4.d.c() && !this.f152029a) {
                SettingsCareModeIntro.K6(this.f152030b.f152062a);
                return;
            }
            SettingsCareModeIntro settingsCareModeIntro2 = this.f152030b.f152062a;
            boolean z17 = !this.f152029a;
            int iB = hp3.e.b(settingsCareModeIntro2.getContext());
            float fN = is4.a.n(settingsCareModeIntro2.getContext());
            if (js4.d.e()) {
                f16 = 1.4f;
                i16 = 5;
            } else {
                i16 = iB;
                f16 = fN;
            }
            if (z17) {
                iB = js4.b.d(settingsCareModeIntro2.getContext());
                fN = js4.b.c(settingsCareModeIntro2.getContext());
                js4.d.j(0);
            } else if (iB < i16) {
                js4.d.j(5);
                fN = f16;
                iB = i16;
            } else {
                js4.d.j(0);
            }
            hp3.e.d(settingsCareModeIntro2.getContext(), fN, iB);
            js4.e.k(hp3.e.c(iB));
            rg0.j1.u().d().i(true);
            rd5.u0 u0Var = rd5.t0.f344539d;
            f9 f9Var = new f9(settingsCareModeIntro2);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(f9Var, 200L, false);
        }
    }
}
