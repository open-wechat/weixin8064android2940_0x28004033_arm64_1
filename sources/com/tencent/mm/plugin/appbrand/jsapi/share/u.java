package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.config.AppBrandCustomLoadingConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class u implements o {

    /* renamed from: a */
    public int f78385a;

    /* renamed from: b */
    public int f78386b;

    /* renamed from: c */
    public String f78387c;

    /* renamed from: d */
    public String f78388d;

    /* renamed from: e */
    public String f78389e;

    /* renamed from: f */
    public String f78390f;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void a(q qVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject) {
        this.f78385a = jSONObject.optInt("appBrandPriority", -1);
        this.f78388d = jSONObject.optString("liteAppId");
        this.f78389e = jSONObject.optString("liteAppPath");
        this.f78390f = jSONObject.optString("liteAppQuery");
        this.f78387c = jSONObject.optString("liteAppBizData");
        this.f78386b = jSONObject.optInt("liteAppPriority", 0);
        qVar.I.put("is_native_game_card", Boolean.TRUE);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void b(q qVar, SendAppMessageTask sendAppMessageTask, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        AppBrandCustomLoadingConfig appBrandCustomLoadingConfig;
        sendAppMessageTask.B = 6;
        if (vt0.h.f385975a.b(null, qVar.f78340v) && (appBrandCustomLoadingConfig = (appBrandInitConfigWCA0 = c0Var.I0().a0()).f28805u1) != null && !x8.K0(appBrandCustomLoadingConfig.f72776e)) {
            sendAppMessageTask.f78185x1 = appBrandInitConfigWCA0.f28805u1.f72776e;
        }
        sendAppMessageTask.f78188y1 = this.f78385a;
        sendAppMessageTask.f78178u1 = this.f78388d;
        sendAppMessageTask.f78180v1 = this.f78389e;
        sendAppMessageTask.f78182w1 = this.f78390f;
        sendAppMessageTask.A1 = this.f78386b;
        sendAppMessageTask.f78190z1 = this.f78387c;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void c(q qVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void d(q qVar, Intent intent) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public boolean e(q qVar) {
        return false;
    }
}
