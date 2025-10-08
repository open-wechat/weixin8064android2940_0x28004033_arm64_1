package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import uq3.p0;

/* loaded from: classes4.dex */
public class e0 implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ p0 f153918a;

    public e0(FinderLivingAnimWrapper finderLivingAnimWrapper, p0 p0Var) {
        this.f153918a = p0Var;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$3");
        m2.e("FinderLivingAnimWrapper", "onDownloaded, url=" + this.f153918a.iconUrl, null);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$3");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$3");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$3");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$3");
        m2.e("FinderLivingAnimWrapper", "onDownloadError, url=" + this.f153918a.iconUrl, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$3");
    }
}
