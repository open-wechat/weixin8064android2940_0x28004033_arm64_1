package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class kb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx3.g f159650d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f159651e;

    public kb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI, nx3.g gVar) {
        this.f159651e = snsAdNativeLandingPagesUI;
        this.f159650d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$18");
        List list = SnsAdNativeLandingPagesUI.f156951k3;
        SnsMethodCalculate.markStartTimeMs("access$5400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = this.f159651e.f156999s2;
        SnsMethodCalculate.markEndTimeMs("access$5400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (z16) {
            ws3.c cVarA = ws3.c.a();
            String str = this.f159650d.f315124d;
            cVarA.getClass();
            SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
            cVarA.f416938e = str;
            v63.d dVar = cVarA.f416939f;
            if (dVar != null) {
                dVar.enable();
                cVarA.f416939f.f379358g = cVarA;
            }
            SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$18");
    }
}
