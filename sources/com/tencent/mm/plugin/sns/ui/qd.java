package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class qd implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f160368a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sd f160369b;

    public qd(sd sdVar, String str) {
        this.f160369b = sdVar;
        this.f160368a = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$3");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "onDownloaded succ", null);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$3");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$3");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$3");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$3");
        StringBuilder sb6 = new StringBuilder("onDownloadError, snsId=");
        sd sdVar = this.f160369b;
        sb6.append(sd.c(sdVar) == null ? "" : Long.valueOf(sd.c(sdVar).field_snsId));
        sb6.append(", url=");
        sb6.append(this.f160368a);
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdPressGestureCtrl", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$3");
    }
}
