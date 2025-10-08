package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.launching.AppBrandCgiPrefetchedResp;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78536d;

    /* renamed from: e */
    public final /* synthetic */ int f78537e;

    /* renamed from: f */
    public final /* synthetic */ int f78538f;

    /* renamed from: g */
    public final /* synthetic */ y f78539g;

    public x(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, int i17, y yVar) {
        this.f78536d = c0Var;
        this.f78537e = i16;
        this.f78538f = i17;
        this.f78539g = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f78536d;
        com.tencent.mm.plugin.appbrand.launching.n nVar = (com.tencent.mm.plugin.appbrand.launching.n) c0Var.I0().Z1.b();
        String str = c0Var.I0().a0().f28808w;
        kotlin.jvm.internal.o.d(str);
        AppBrandCgiPrefetchedResp appBrandCgiPrefetchedRespB = nVar.b(this.f78537e, str);
        y yVar = this.f78539g;
        int i16 = this.f78538f;
        if (appBrandCgiPrefetchedRespB != null && appBrandCgiPrefetchedRespB.f79464e == 0) {
            HashMap map = new HashMap();
            map.put("fetchedData", appBrandCgiPrefetchedRespB.f79463d);
            yVar.getClass();
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            c0Var.a(i16, yVar.t("ok", map));
            return;
        }
        yVar.getClass();
        String str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 4);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i16, yVar.u(str3, jSONObject));
    }
}
