package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class j extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: h */
    public static final ThreadPoolExecutor f76312h = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, new LinkedBlockingDeque());

    /* renamed from: g */
    public final l f76313g;

    public j(l lVar) {
        this.f76313g = lVar;
        lVar.f76317a = this;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        B(lVar, jSONObject, i16, lVar.getF139120e());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public final void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        f76312h.submit(new i(this, lVar, c0Var, jSONObject, i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public boolean m() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
