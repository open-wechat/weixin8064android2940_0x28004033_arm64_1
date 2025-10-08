package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.text.TextUtils;
import com.tencent.mm.brandService.GetBizResponse;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75472d;

    /* renamed from: e */
    public final /* synthetic */ int f75473e;

    /* renamed from: f */
    public final /* synthetic */ f0 f75474f;

    public c0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, f0 f0Var) {
        this.f75472d = lVar;
        this.f75473e = i16;
        this.f75474f = f0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        String str;
        GetBizResponse getBizResponse = (GetBizResponse) obj;
        boolean z16 = getBizResponse.f60699d;
        f0 f0Var = this.f75474f;
        int i16 = this.f75473e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75472d;
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("biz", getBizResponse.f60700e);
            f0Var.getClass();
            String str2 = TextUtils.isEmpty(null) ? "ok" : null;
            str = str2 != null ? str2 : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, f0Var.u(str, jSONObject));
            return;
        }
        f0Var.getClass();
        String str4 = getBizResponse.f60702g;
        if (TextUtils.isEmpty(str4)) {
            str4 = "fail:internal error";
        }
        str = str4 != null ? str4 : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 4);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        lVar.a(i16, f0Var.u(str, jSONObject2));
    }
}
