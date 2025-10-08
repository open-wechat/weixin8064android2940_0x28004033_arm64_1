package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.c0 f76304e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f76305f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f76306g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f76307h;

    public i(j jVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, JSONObject jSONObject, int i16) {
        this.f76307h = jVar;
        this.f76303d = lVar;
        this.f76304e = c0Var;
        this.f76305f = jSONObject;
        this.f76306g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var = this.f76304e;
        int i16 = this.f76306g;
        j jVar = this.f76307h;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76303d;
        if (lVar.isRunning()) {
            try {
                v vVarA = jVar.f76313g.a(lVar, c0Var, this.f76305f);
                if (c0Var.p()) {
                    lVar.a(i16, jVar.v(lVar, (com.tencent.mm.plugin.appbrand.jsruntime.t) c0Var, vVarA.f76511b, vVarA.f76510a));
                } else {
                    lVar.a(i16, jVar.x(lVar, vVarA.f76511b, vVarA.f76510a));
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("Luggage.BaseNFSApiAsync", th6, "%s.invoke, appId=%s, callbackId=%d", jVar.f76313g.getClass().getName(), lVar.getAppId(), Integer.valueOf(i16));
                x3.h(new h(this, th6));
                lVar.a(i16, jVar.o("fail:internal error"));
            }
        }
    }
}
