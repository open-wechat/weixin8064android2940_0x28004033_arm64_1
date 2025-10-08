package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ int f75467d;

    /* renamed from: e */
    public final /* synthetic */ String f75468e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75469f;

    /* renamed from: g */
    public final /* synthetic */ int f75470g;

    /* renamed from: h */
    public final /* synthetic */ f0 f75471h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(int i16, String str, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i17, f0 f0Var) {
        super(1);
        this.f75467d = i16;
        this.f75468e = str;
        this.f75469f = lVar;
        this.f75470g = i17;
        this.f75471h = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String str;
        String draftData = (String) obj;
        kotlin.jvm.internal.o.g(draftData, "draftData");
        boolean z16 = draftData.length() == 0;
        f0 f0Var = this.f75471h;
        int i16 = this.f75470g;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75469f;
        String str2 = this.f75468e;
        int i17 = this.f75467d;
        if (z16) {
            m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "read draft is empty, draftType: " + i17 + ", scene:" + str2, null);
            f0Var.getClass();
            String str3 = TextUtils.isEmpty(null) ? "fail:jsapi returns empty data" : null;
            str = str3 != null ? str3 : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 107);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, f0Var.u(str, jSONObject));
        } else {
            m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "read draft success, draftType: " + i17 + ", scene:" + str2, null);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("draftData", draftData);
            f0Var.getClass();
            String str5 = TextUtils.isEmpty(null) ? "ok" : null;
            str = str5 != null ? str5 : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, f0Var.u(str, jSONObject2));
        }
        return oh5.f0.f319900a;
    }
}
