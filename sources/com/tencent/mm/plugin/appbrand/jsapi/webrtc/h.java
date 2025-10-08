package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import org.webrtc.PerformanceStatistics;
import org.webrtc.RendererCommon;

/* loaded from: classes8.dex */
public final class h implements RendererCommon.RendererEvents {

    /* renamed from: d */
    public final /* synthetic */ i f78899d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f78900e;

    /* renamed from: f */
    public final /* synthetic */ int f78901f;

    public h(i iVar, com.tencent.luggage.sdk.jsapi.component.b bVar, int i16) {
        this.f78899d = iVar;
        this.f78900e = bVar;
        this.f78901f = i16;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public void onFirstFrameRendered() {
        this.f78899d.Q(this.f78900e, this.f78901f);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public void onFrameResolutionChanged(int i16, int i17, int i18) {
        m2.j("MicroMsg.JsApiInsertWebRTCRendererView", "hy: onFrameResolutionChanged " + i16 + " * " + i17, null);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public void onRenderStats(PerformanceStatistics performanceStatistics) {
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e;
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var;
        kotlin.jvm.internal.o.g(performanceStatistics, "performanceStatistics");
        m2.j("MicroMsg.JsApiInsertWebRTCRendererView", "hy: current render stats: " + performanceStatistics, null);
        com.tencent.luggage.sdk.jsapi.component.b bVar = this.f78900e;
        com.tencent.mm.plugin.appbrand.service.c0 c0VarC1 = ((h7) bVar).c1();
        if (c0VarC1 == null || (f139120e = c0VarC1.getF139120e()) == null || (f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class)) == null) {
            return;
        }
        f0Var.post(new g(bVar, performanceStatistics));
    }
}
