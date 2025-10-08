package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class ed implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ ReportStorageSizeTask f73588d;

    public ed(ReportStorageSizeTask reportStorageSizeTask) {
        this.f73588d = reportStorageSizeTask;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "MicroMsg.AppBrand.ReportStorageSizeTask#" + this.f73588d.f70549f;
    }

    @Override // java.lang.Runnable
    public void run() {
        ReportStorageSizeTask reportStorageSizeTask = this.f73588d;
        try {
            ReportStorageSizeTask.x(reportStorageSizeTask);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ReportStorageSizeTask", "doReport appId:%s, e:%s", reportStorageSizeTask.f70549f, th6);
        }
    }
}
