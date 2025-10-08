package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class u implements g {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77414a;

    /* renamed from: b */
    public final /* synthetic */ int f77415b;

    /* renamed from: c */
    public final /* synthetic */ s f77416c;

    public u(s sVar, com.tencent.mm.plugin.appbrand.y yVar, int i16) {
        this.f77416c = sVar;
        this.f77414a = yVar;
        this.f77415b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g
    public void a(boolean z16, String str) throws JSONException {
        String str2;
        String str3;
        String str4;
        s sVar = this.f77416c;
        int i16 = this.f77415b;
        com.tencent.mm.plugin.appbrand.y yVar = this.f77414a;
        if (z16) {
            sVar.getClass();
            str3 = TextUtils.isEmpty(null) ? "ok" : null;
            str4 = str3 != null ? str3 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, sVar.u(str4, jSONObject));
            return;
        }
        StringBuilder sb6 = new StringBuilder("fail");
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = " " + str;
        }
        sb6.append(str2);
        String string = sb6.toString();
        sVar.getClass();
        str3 = TextUtils.isEmpty(null) ? string : null;
        str4 = str3 != null ? str3 : "";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        yVar.a(i16, sVar.u(str4, jSONObject2));
    }
}
