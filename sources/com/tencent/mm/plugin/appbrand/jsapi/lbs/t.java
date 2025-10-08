package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class t implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ g1 f76679d;

    public t(u uVar, g1 g1Var) {
        this.f76679d = g1Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (bVar == r11.b.DESTROYED) {
            m2.j("MicroMsg.AppBrand.JsApiEnableLocationUpdateWxa", "AppRunningState.DESTROYED, uninit", null);
            this.f76679d.i();
            return;
        }
        if (bVar == r11.b.SUSPEND) {
            m2.j("MicroMsg.AppBrand.JsApiEnableLocationUpdateWxa", "AppRunningState.SUSPEND, suspendListening", null);
            g1 g1Var = this.f76679d;
            g1Var.f76630o = false;
            g1Var.k(3);
            return;
        }
        if (bVar == r11.b.FOREGROUND) {
            m2.j("MicroMsg.AppBrand.JsApiEnableLocationUpdateWxa", "AppRunningState.FOREGROUND, resumeListening", null);
            g1 g1Var2 = this.f76679d;
            if (g1Var2.f76630o) {
                g1Var2.f76630o = false;
                return;
            } else {
                g1Var2.k(4);
                return;
            }
        }
        if (bVar == r11.b.BACKGROUND) {
            if (this.f76679d.f76632q) {
                m2.j("MicroMsg.AppBrand.JsApiEnableLocationUpdateWxa", "AppRunningState.BACKGROUND, do nothing", null);
                return;
            }
            m2.j("MicroMsg.AppBrand.JsApiEnableLocationUpdateWxa", "AppRunningState.BACKGROUND, stopListening", null);
            g1 g1Var3 = this.f76679d;
            g1Var3.f76630o = false;
            g1Var3.k(2);
        }
    }
}
