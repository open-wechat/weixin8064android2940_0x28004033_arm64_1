package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import com.tencent.mm.libmmwebrtc.MMWebRTCBinding;
import com.tencent.mm.plugin.appbrand.page.h7;
import org.webrtc.PerformanceStatistics;

/* loaded from: classes8.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f78894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PerformanceStatistics f78895e;

    public g(com.tencent.luggage.sdk.jsapi.component.b bVar, PerformanceStatistics performanceStatistics) {
        this.f78894d = bVar;
        this.f78895e = performanceStatistics;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMWebRTCBinding mMWebRTCBinding;
        com.tencent.luggage.sdk.jsapi.component.service.z zVar = ((h7) this.f78894d).c1().L;
        synchronized (zVar) {
            mMWebRTCBinding = zVar.f29068h;
        }
        if (mMWebRTCBinding != null) {
            mMWebRTCBinding.onRenderStats(this.f78895e);
        }
    }
}
