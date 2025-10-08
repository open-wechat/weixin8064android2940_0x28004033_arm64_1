package qs3;

import android.app.Activity;
import android.view.Window;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.z3;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f339549a = new f0();

    public final z3 a(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("newKeyboardHeightProvider", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghKeyboardHeightHelper");
        kotlin.jvm.internal.o.g(activity, "activity");
        h0 h0Var = new h0();
        SnsMethodCalculate.markStartTimeMs("newKeyboardHeightProvider", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghKeyboardHeightHelper");
        SnsMethodCalculate.markStartTimeMs("supportVangoghKeyboardHeight", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
        iw1.e0 e0Var = (iw1.e0) n0.c(iw1.e0.class);
        z3 z3Var = null;
        if (e0Var == null) {
            SnsMethodCalculate.markEndTimeMs("supportVangoghKeyboardHeight", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
        } else {
            int iSa = ((oy1.e) e0Var).sa(iw1.c0.clicfg_sns_ad_vangogh_page_support_keyboard_height_provider, 1);
            m2.j("SnsAd.DynamicCanvas", "Vangogh page keyboard height provider: the switch value is " + iSa, null);
            z = iSa > 0;
            SnsMethodCalculate.markEndTimeMs("supportVangoghKeyboardHeight", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
        }
        if (z) {
            Window window = activity.getWindow();
            if (window != null) {
                window.setSoftInputMode(48);
            }
            z3Var = new z3(activity);
            z3Var.f197543b = h0Var;
        }
        SnsMethodCalculate.markEndTimeMs("newKeyboardHeightProvider", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghKeyboardHeightHelper");
        SnsMethodCalculate.markEndTimeMs("newKeyboardHeightProvider", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghKeyboardHeightHelper");
        return z3Var;
    }
}
