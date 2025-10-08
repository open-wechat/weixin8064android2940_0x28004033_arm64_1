package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v8 implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ w8 f160758a;

    public v8(w8 w8Var) {
        this.f160758a = w8Var;
    }

    @Override // mx3.e0
    public void b(String str) {
        w8 w8Var = this.f160758a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2$1");
        try {
            SightVideoFullScreenView sightVideoFullScreenView = w8Var.f160901a;
            int i16 = SightVideoFullScreenView.f156910x0;
            SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            sightVideoFullScreenView.f156928v = false;
            SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            SightVideoFullScreenView sightVideoFullScreenView2 = w8Var.f160901a;
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            sightVideoFullScreenView2.f156929w = true;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "onDownloaded", null);
            SightVideoFullScreenView.b(w8Var.f160901a).j(str);
            SightVideoFullScreenView sightVideoFullScreenView3 = w8Var.f160901a;
            SnsMethodCalculate.markStartTimeMs("access$1002", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            sightVideoFullScreenView3.f156926t = str;
            SnsMethodCalculate.markEndTimeMs("access$1002", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2$1");
        try {
            SightVideoFullScreenView.j(this.f160758a.f160901a);
            com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "onStartDownload", null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2$1");
        SightVideoFullScreenView sightVideoFullScreenView = this.f160758a.f160901a;
        int i16 = SightVideoFullScreenView.f156910x0;
        SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        sightVideoFullScreenView.f156928v = true;
        SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", "onDownloadError", null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$2$1");
    }
}
