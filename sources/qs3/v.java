package qs3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public abstract class v {
    public static final boolean a() {
        SnsMethodCalculate.markStartTimeMs("supportVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
        try {
            boolean z16 = true;
            int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_ad_landing_page_dynamic_canvas_ui, 1);
            m2.j("SnsAd.DynamicCanvas", "DynamicCanvasSwitch:: the switch value is " + iSa, null);
            if (iSa <= 0) {
                z16 = false;
            }
            SnsMethodCalculate.markEndTimeMs("supportVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            return z16;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("supportVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            return false;
        }
    }
}
