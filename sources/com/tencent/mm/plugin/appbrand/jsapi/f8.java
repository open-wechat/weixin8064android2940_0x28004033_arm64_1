package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f76101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f76102e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f76103f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g8 f76104g;

    public f8(AppBrandRuntime appBrandRuntime, com.tencent.mm.plugin.appbrand.y yVar, int i16, g8 g8Var) {
        this.f76101d = appBrandRuntime;
        this.f76102e = yVar;
        this.f76103f = i16;
        this.f76104g = g8Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) this.f76101d;
        ((com.tencent.mm.plugin.appbrand.id) k6Var.U1.b()).f73932c = true;
        com.tencent.mm.plugin.appbrand.launching.n2.a(k6Var);
        g8 g8Var = this.f76104g;
        g8Var.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f76102e.a(this.f76103f, g8Var.u(str, jSONObject));
    }
}
