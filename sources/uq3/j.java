package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class j implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ k f374949a;

    public j(k kVar) {
        this.f374949a = kVar;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo$2");
        k kVar = this.f374949a;
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        kVar.f374964h = false;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        m2.j("AdDragInfo", "onDownloaded, url=" + this.f374949a.dragImagUrl, null);
        ((rd5.t0) rd5.t0.f344539d).g(new i(this, str));
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo$2");
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        k kVar = this.f374949a;
        kVar.f374964h = false;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        m2.s("AdDragInfo", "onDownloadError, url=" + kVar.dragImagUrl, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo$2");
    }
}
