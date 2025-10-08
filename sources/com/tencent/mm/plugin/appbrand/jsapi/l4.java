package com.tencent.mm.plugin.appbrand.jsapi;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class l4 extends k4 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.k4
    public Bitmap C(com.tencent.mm.plugin.appbrand.t8 t8Var) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) t8Var;
        com.tencent.mm.plugin.appbrand.k6 k6VarI0 = c0Var.I0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCaptureScreenWC", "getBitmapFromView appId:%s, isGame:%b", k6VarI0.f70470m, Boolean.valueOf(k6VarI0.L1()));
        if (!k6VarI0.L1()) {
            return super.C(c0Var);
        }
        hd.p pVar = (hd.p) c0Var.H0(hd.p.class);
        if (pVar != null) {
            return ((hd.a) pVar).y().f30030n.d();
        }
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiCaptureScreenWC", new hd.r(), "hy: you're not on game service!", new Object[0]);
        return null;
    }
}
