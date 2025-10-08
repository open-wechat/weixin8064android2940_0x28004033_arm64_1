package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class q implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f154821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154822e;

    public q(AdLandingPagesProxy adLandingPagesProxy, String str) {
        this.f154822e = adLandingPagesProxy;
        this.f154821d = str;
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$CDNMediaDownloadListener");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "onImageFinish, mediaId=" + str + ", isOk=" + z16, null);
        String str2 = this.f154821d;
        if (!x8.N0(str, str2) && str.equals(str2)) {
            this.f154822e.CLIENT_CALL("onImgDownloadCallback", str, Boolean.valueOf(z16));
            l4.Zb().w(this);
        }
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$CDNMediaDownloadListener");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$CDNMediaDownloadListener");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$CDNMediaDownloadListener");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$CDNMediaDownloadListener");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "onSightFinish, mediaId=" + str + ", isOk=" + z16, null);
        String str2 = this.f154821d;
        if (!x8.N0(str, str2) && str.equals(str2)) {
            this.f154822e.CLIENT_CALL("onSightDownloadCallback", str, Boolean.valueOf(z16));
            l4.Zb().w(this);
        }
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$CDNMediaDownloadListener");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$CDNMediaDownloadListener");
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$CDNMediaDownloadListener");
    }
}
