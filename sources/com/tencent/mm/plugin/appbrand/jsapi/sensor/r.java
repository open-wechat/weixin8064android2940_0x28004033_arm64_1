package com.tencent.mm.plugin.appbrand.jsapi.sensor;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ androidx.lifecycle.y f78136d;

    /* renamed from: e */
    public final /* synthetic */ u f78137e;

    public r(u uVar, androidx.lifecycle.y yVar) {
        this.f78137e = uVar;
        this.f78136d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f78136d.getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.appbrand.jsapi.sensor.JsApiEnableDeviceOrientation$1$1
            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
            public void onDestroyed() {
                u uVar = this.f78076d.f78137e;
                if (uVar.f78141g) {
                    uVar.f78142h.disable();
                    uVar.f78142h = null;
                    uVar.f78141g = false;
                }
            }
        });
    }
}
