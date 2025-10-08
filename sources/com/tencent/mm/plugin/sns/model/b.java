package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public class b implements mx3.r1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f154271a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f154272b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154273c;

    public b(AdLandingPagesProxy adLandingPagesProxy, long j16, long j17) {
        this.f154273c = adLandingPagesProxy;
        this.f154271a = j16;
        this.f154272b = j17;
    }

    @Override // mx3.r1
    public int a(boolean z16, String str, Map map) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$11");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "doRequestDynamicCanvasXml callback, isSuccess is " + z16 + ", pageId is " + this.f154271a, null);
            this.f154273c.CLIENT_CALL("onGetAdCanvasXmlFromNet", Long.valueOf(this.f154272b), Boolean.valueOf(z16), str);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "doRequestDynamicCanvasXml callback, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$11");
        return 0;
    }
}
