package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;

/* loaded from: classes8.dex */
public class g2 extends d2 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.d2
    public JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask C(com.tencent.mm.plugin.appbrand.jsapi.f fVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        return new JsApiSetBackgroundAudioStateWC$SetBackgroundAudioListenerTaskWC(fVar, lVar, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.d2
    public JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask D(final com.tencent.mm.plugin.appbrand.jsapi.f fVar, final com.tencent.mm.plugin.appbrand.jsapi.l lVar, final int i16) {
        return new JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask(fVar, lVar, i16) { // from class: com.tencent.mm.plugin.appbrand.jsapi.audio.JsApiSetBackgroundAudioStateWC$SetBackgroundAudioStateTaskWC
            @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask
            public String x(String str) {
                return py2.a.a() + str.hashCode();
            }
        };
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.d2
    public void E(String str, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        if (this.f74716g != null) {
            h21.o0 o0Var = (h21.o0) lVar.b(h21.o0.class);
            this.f74716g.f74604i = o0Var.f258277r.f71036d;
            JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask = this.f74716g;
            jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74605m = o0Var.f258266d;
            jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74606n = AppBrandRuntimeWCAccessible.a(lVar);
            Integer numValueOf = Integer.valueOf(this.f74716g.f74604i);
            JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask2 = this.f74716g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "pkgType:%d, brandName:%s, appUserName", numValueOf, jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask2.f74605m, jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask2.f74606n);
            nt0.i2 i2VarC = nt0.k2.d().c(str, true);
            synchronized (i2VarC) {
                if (((com.tencent.mm.plugin.appbrand.ui.banner.w) i2VarC.c("StickyBannerChangeListener", null)) == null) {
                    f2 f2Var = new f2(this, i2VarC);
                    i2VarC.i("pkgType", Integer.valueOf(o0Var.f258277r.f71036d));
                    i2VarC.i("StickyBannerChangeListener", f2Var);
                    i2VarC.i("appId", lVar.getAppId());
                }
                JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask3 = this.f74716g;
                if (jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask3 instanceof JsApiSetBackgroundAudioStateWC$SetBackgroundAudioListenerTaskWC) {
                    ((JsApiSetBackgroundAudioStateWC$SetBackgroundAudioListenerTaskWC) jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask3).getClass();
                    ((JsApiSetBackgroundAudioStateWC$SetBackgroundAudioListenerTaskWC) jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask3).f74624u = i2VarC;
                }
            }
        }
    }
}
