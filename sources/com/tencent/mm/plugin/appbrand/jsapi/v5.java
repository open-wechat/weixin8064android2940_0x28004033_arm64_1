package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class v5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f78593d;

    /* renamed from: e */
    public final /* synthetic */ JsApiGetAppConfigTask f78594e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78595f;

    /* renamed from: g */
    public final /* synthetic */ int f78596g;

    /* renamed from: h */
    public final /* synthetic */ w5 f78597h;

    public v5(w5 w5Var, int i16, JsApiGetAppConfigTask jsApiGetAppConfigTask, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i17) {
        this.f78597h = w5Var;
        this.f78593d = i16;
        this.f78594e = jsApiGetAppConfigTask;
        this.f78595f = c0Var;
        this.f78596g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashMap map = new HashMap();
        StringBuilder sb6 = new StringBuilder("");
        int i16 = this.f78593d;
        sb6.append(i16);
        map.put("type", sb6.toString());
        JsApiGetAppConfigTask jsApiGetAppConfigTask = this.f78594e;
        map.put("data", jsApiGetAppConfigTask.f74106h);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetAppConfig", "getAppConfig type:%d,data:\n%s", Integer.valueOf(i16), jsApiGetAppConfigTask.f74106h);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(jsApiGetAppConfigTask.f74106h);
        w5 w5Var = this.f78597h;
        int i17 = this.f78596g;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f78595f;
        if (zK0) {
            c0Var.a(i17, w5Var.o("fail"));
        } else {
            c0Var.a(i17, w5Var.r("ok", map));
        }
        jsApiGetAppConfigTask.r();
    }
}
