package com.tencent.mm.plugin.taskbar.ui;

import com.tencent.mm.autogen.events.SaveLocationForAppBrandReportEvent;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandLocationInfo;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import dl.ns;

/* loaded from: classes8.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LocalUsageInfo f162730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f162731e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f162732f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162733g;

    public k1(TaskBarView taskBarView, LocalUsageInfo localUsageInfo, int i16, AppBrandStatObject appBrandStatObject) {
        this.f162733g = taskBarView;
        this.f162730d = localUsageInfo;
        this.f162731e = i16;
        this.f162732f = appBrandStatObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        TaskBarView taskBarView = this.f162733g;
        taskBarView.A2 = 13;
        LocalUsageInfo localUsageInfo = this.f162730d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "launchAppBrand appId:%s, appPath: %s", localUsageInfo.f71955e, localUsageInfo.f71959i);
        taskBarView.getClass();
        ((com.tencent.mm.feature.appbrand.support.c0) ((yr.j) bv4.n0.c(yr.j.class))).da();
        AppBrandLocationInfo appBrandLocationInfo = com.tencent.mm.plugin.appbrand.appusage.j0.f72074m.f71939i;
        boolean z16 = appBrandLocationInfo != null && appBrandLocationInfo.a();
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "sendLocationToAppBrandProcess isLocationIn10Minutes:%b", Boolean.valueOf(z16));
            SaveLocationForAppBrandReportEvent saveLocationForAppBrandReportEvent = new SaveLocationForAppBrandReportEvent();
            String str = localUsageInfo.f71955e;
            ns nsVar = saveLocationForAppBrandReportEvent.f52070g;
            nsVar.f213701a = str;
            nsVar.f213702b = localUsageInfo.f71954d;
            nsVar.f213703c = this.f162731e;
            nsVar.f213704d = appBrandLocationInfo.f71940d;
            nsVar.f213705e = appBrandLocationInfo.f71941e;
            nsVar.f213706f = appBrandLocationInfo.f71942f;
            nsVar.f213707g = appBrandLocationInfo.f71943g;
            nsVar.f213708h = appBrandLocationInfo.f71944h;
            nsVar.f213709i = appBrandLocationInfo.f71945i;
            nsVar.f213710j = System.currentTimeMillis() - appBrandLocationInfo.f71946m;
            saveLocationForAppBrandReportEvent.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "sendLocationToAppBrandProcess location is invalid", null);
        }
        ((oc) ((b5) bv4.n0.c(b5.class))).Fa(taskBarView.getContext(), localUsageInfo.f71954d, localUsageInfo.f71955e, localUsageInfo.f71956f, -1, localUsageInfo.f71959i, this.f162732f);
    }
}
