package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class l7 implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ String f155598a;

    /* renamed from: b */
    public final /* synthetic */ String f155599b;

    /* renamed from: c */
    public final /* synthetic */ long f155600c;

    /* renamed from: d */
    public final /* synthetic */ p7 f155601d;

    public l7(p7 p7Var, String str, String str2, long j16) {
        this.f155601d = p7Var;
        this.f155598a = str;
        this.f155599b = str2;
        this.f155600c = j16;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6$1");
        StringBuilder sb6 = new StringBuilder("downloadSightForAdLandingPages succ, video view height ");
        p7 p7Var = this.f155601d;
        sb6.append(p7Var.f155675a.f155313n.getHeight());
        sb6.append(", player height ");
        x7 x7Var = p7Var.f155675a;
        sb6.append(x7.c0(x7Var).getHeight());
        sb6.append(", timeCost=");
        sb6.append(System.currentTimeMillis() - this.f155600c);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", sb6.toString(), null);
        x7.h0(x7Var, false);
        SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7Var.V = str;
        SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7.c0(x7Var).j(str);
        SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7Var.W = true;
        SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6$1");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent", "downloadSightForAdLandingPages fail:" + this.f155598a, null);
        p7 p7Var = this.f155601d;
        x7.h0(p7Var.f155675a, true);
        x7 x7Var = p7Var.f155675a;
        String str = this.f155599b;
        x7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("delErrFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            String str2 = "0";
            int i16 = 0;
            if (com.tencent.mm.vfs.w6.k(str)) {
                str2 = "1";
                if (com.tencent.mm.vfs.w6.h(str)) {
                    i16 = 1;
                }
            }
            pw3.d0.a("sight_del_err_file", str2, 1, i16, "http|" + com.tencent.mm.sdk.platformtools.w4.c(com.tencent.mm.sdk.platformtools.a3.f181960a));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent", "delErrorFile exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("delErrFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6$1");
    }
}
