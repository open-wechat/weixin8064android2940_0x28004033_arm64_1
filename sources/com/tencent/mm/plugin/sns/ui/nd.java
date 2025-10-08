package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class nd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f160023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sd f160024e;

    public nd(sd sdVar, long j16) {
        this.f160024e = sdVar;
        this.f160023d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        sd sdVar = this.f160024e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$1");
        try {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
            f9 f9Var = sdVar.f160552e;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
            boolean zG = f9Var.f158536g.g();
            int i16 = sd.a(sdVar).f156426a;
            int i17 = sd.a(sdVar).f156427b;
            int i18 = sd.a(sdVar).f156433h;
            long j16 = sd.a(sdVar).f156426a;
            long j17 = this.f160023d;
            if (j17 < j16 || j17 > sd.a(sdVar).f156427b || !zG) {
                sdVar.d();
            } else {
                sdVar.e();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdPressGestureCtrl", "checkLongPressGesture, exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$1");
    }
}
