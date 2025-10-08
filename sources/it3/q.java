package it3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;

/* loaded from: classes.dex */
public abstract class q {
    public static final boolean a() {
        SnsMethodCalculate.markStartTimeMs("supportLandingPageWithMagicBrush", "com.tencent.mm.plugin.sns.ad.magicbrush.SnsAdMagicBrushSwitch");
        try {
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_ad_landing_page_magic_brush, 0);
            m2.j("SnsAdMagicBrushSwitch", "SnsAdMagicBrushSwitch:: the switch value is " + iSa, null);
            boolean z16 = iSa > 0;
            SnsMethodCalculate.markEndTimeMs("supportLandingPageWithMagicBrush", "com.tencent.mm.plugin.sns.ad.magicbrush.SnsAdMagicBrushSwitch");
            return z16;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("supportLandingPageWithMagicBrush", "com.tencent.mm.plugin.sns.ad.magicbrush.SnsAdMagicBrushSwitch");
            return false;
        }
    }
}
