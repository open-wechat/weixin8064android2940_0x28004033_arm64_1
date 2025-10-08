package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes.dex */
public final class v implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f78857d;

    /* renamed from: e */
    public final /* synthetic */ int f78858e;

    /* renamed from: f */
    public final /* synthetic */ w f78859f;

    public v(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16, w wVar) {
        this.f78857d = c0Var;
        this.f78858e = i16;
        this.f78859f = wVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        IPCLong iPCLong = (IPCLong) obj;
        long j16 = iPCLong.f64405d;
        w wVar = this.f78859f;
        int i16 = this.f78858e;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f78857d;
        if (j16 >= 0) {
            m2.j("MicroMsg.JsApiGetWCCoinBalance", oa.b.SUCCESS, null);
            HashMap mapH = c1.h(new oh5.l("balance", Long.valueOf(iPCLong.f64405d)));
            wVar.getClass();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            mapH.put("errno", 0);
            c0Var.a(i16, wVar.t("ok", mapH));
            return;
        }
        m2.e("MicroMsg.JsApiGetWCCoinBalance", "fail", null);
        wVar.getClass();
        String str2 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 4);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i16, wVar.u(str2, jSONObject));
    }
}
