package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import wq4.js3;

/* loaded from: classes8.dex */
public class p0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75211a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.c0 f75212b;

    /* renamed from: c */
    public final /* synthetic */ int f75213c;

    /* renamed from: d */
    public final /* synthetic */ q0 f75214d;

    public p0(q0 q0Var, com.tencent.mm.plugin.appbrand.y yVar, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, int i16) {
        this.f75214d = q0Var;
        this.f75211a = yVar;
        this.f75212b = c0Var;
        this.f75213c = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        q0 q0Var = this.f75214d;
        String strK = q0Var.k();
        com.tencent.mm.plugin.appbrand.y yVar = this.f75211a;
        com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var = this.f75212b;
        boolean zC = yVar.c(strK, c0Var);
        int i18 = this.f75213c;
        if (!zC) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiAdOperateWXData[AppBrandSplashAd]", "cgi callback, callbackId:%s, service not running or preloaded", Integer.valueOf(i18));
            return;
        }
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            if (fVar instanceof js3) {
                js3 js3Var = (js3) fVar;
                if (js3Var.f402659d.f399330d != 0) {
                    yVar.E(i18, q0Var.o("fail:errorCode:" + js3Var.f402659d.f399330d + ",errorMsg:" + js3Var.f402659d.f399331e), c0Var);
                    return;
                }
                String strI = js3Var.f402660e.i();
                if (x8.K0(strI)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiAdOperateWXData[AppBrandSplashAd]", "cgi success, data is null", null);
                    yVar.E(i18, q0Var.o("fail invalid response"), c0Var);
                    return;
                }
                String appId = yVar.getAppId();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Map map = g11.j.f235055a;
                try {
                    if (g11.a0.b(appId).f235037r == 0) {
                        g11.a0.b(appId).f235037r = jCurrentTimeMillis;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAdOperateWXData[AppBrandSplashAd]", "cgi success, callbackId:%s, callback data:%s", Integer.valueOf(i18), js3Var.f402660e.i());
                    HashMap map2 = new HashMap();
                    map2.put("data", strI);
                    yVar.E(i18, q0Var.r("ok", map2), c0Var);
                    return;
                } catch (NullPointerException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "setAdOperateCallbackSendTime npe, appId:%s, runtime:%s", appId, com.tencent.mm.plugin.appbrand.l.b(appId));
                    throw e16;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiAdOperateWXData[AppBrandSplashAd]", "cgi fail, errType:%s, errCode:%s, errMsg:%s, response:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, oVar.f66621b.f66604a);
        yVar.E(i18, q0Var.o("fail invalid response"), c0Var);
    }
}
