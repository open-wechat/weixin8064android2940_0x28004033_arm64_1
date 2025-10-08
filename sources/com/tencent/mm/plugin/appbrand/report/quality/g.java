package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.AppStartupPerformanceReportBundle;
import com.tencent.mm.plugin.appbrand.report.model.kv_14609;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f83108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppStartupPerformanceReportBundle f83109e;

    public g(h hVar, k6 k6Var, AppStartupPerformanceReportBundle appStartupPerformanceReportBundle) {
        this.f83108d = k6Var;
        this.f83109e = appStartupPerformanceReportBundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        QualitySessionRuntime qualitySessionRuntimeA = c.a(this.f83108d);
        if (qualitySessionRuntimeA == null) {
            return;
        }
        for (kv_14609 kv_14609Var : this.f83109e.f79535f) {
            k61.c cVar = new k61.c();
            cVar.f286591a = "loadPackage";
            long j16 = kv_14609Var.f82947v;
            cVar.f286592b = j16;
            cVar.f286593c = j16 + kv_14609Var.f82940o;
            String str = kv_14609Var.f82937i;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            cVar.b(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, str);
            int i16 = kv_14609Var.f82945t;
            if (i16 > 0) {
                cVar.b("size", Integer.valueOf(i16));
            } else {
                cVar.b("size", Integer.valueOf(kv_14609Var.f82944s));
            }
            try {
                cVar.a((com.tencent.mm.plugin.appbrand.service.c0) qualitySessionRuntimeA.f83052p.f70473p);
            } catch (Exception unused) {
            }
        }
    }
}
