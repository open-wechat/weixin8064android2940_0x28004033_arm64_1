package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;

/* loaded from: classes8.dex */
public class s0 extends p0 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.p0
    public JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask C(com.tencent.mm.plugin.appbrand.jsapi.f fVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        return new JsApiSetBackgroundAudioStateWC$SetBackgroundAudioListenerTaskWC(fVar, (com.tencent.luggage.sdk.jsapi.component.service.x) lVar, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.p0
    public void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = (com.tencent.luggage.sdk.jsapi.component.service.x) lVar;
        if (this.f74803g != null) {
            AppBrandSysConfigLU appBrandSysConfigLUI0 = xVar.getRuntime().i0();
            this.f74803g.f74604i = appBrandSysConfigLUI0.f258277r.f71036d;
            JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask = this.f74803g;
            jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74605m = appBrandSysConfigLUI0.f258266d;
            jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74606n = AppBrandRuntimeWCAccessible.a(xVar);
            String strA = nt0.k2.a("AppBrandService#" + xVar.hashCode());
            nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
            synchronized (i2VarC) {
                if (((com.tencent.mm.plugin.appbrand.ui.banner.w) i2VarC.c("StickyBannerChangeListener", null)) == null) {
                    q0 q0Var = new q0(this, i2VarC);
                    h21.o0 o0Var = (h21.o0) xVar.b(h21.o0.class);
                    if (o0Var != null) {
                        i2VarC.i("pkgType", Integer.valueOf(o0Var.f258277r.f71036d));
                    }
                    i2VarC.i("StickyBannerChangeListener", q0Var);
                    i2VarC.i("appId", xVar.getAppId());
                }
                if (((com.tencent.mm.plugin.appbrand.v0) i2VarC.c("AppBrandLifeCycle.Listener", null)) == null) {
                    r0 r0Var = new r0(this, i2VarC, strA);
                    i2VarC.i("AppBrandLifeCycle.Listener", r0Var);
                    this.f74803g.f74601f = r0Var;
                }
                JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask2 = this.f74803g;
                if (jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask2 instanceof JsApiSetBackgroundAudioStateWC$SetBackgroundAudioListenerTaskWC) {
                    ((JsApiSetBackgroundAudioStateWC$SetBackgroundAudioListenerTaskWC) jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask2).getClass();
                    ((JsApiSetBackgroundAudioStateWC$SetBackgroundAudioListenerTaskWC) jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask2).f74624u = i2VarC;
                }
            }
        }
    }
}
