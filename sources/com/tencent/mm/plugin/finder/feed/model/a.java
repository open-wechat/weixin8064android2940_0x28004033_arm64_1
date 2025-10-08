package com.tencent.mm.plugin.finder.feed.model;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class a extends com.tencent.mm.plugin.finder.feed.model.internal.a {

    /* renamed from: d */
    public final long f101817d;

    /* renamed from: e */
    public final String f101818e;

    /* renamed from: f */
    public final String f101819f;

    /* renamed from: g */
    public final String f101820g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(long j16, lf0.g data) throws JSONException {
        super(j16);
        kotlin.jvm.internal.o.g(data, "data");
        this.f101817d = j16;
        this.f101819f = "";
        this.f101820g = "";
        this.f101818e = data.optString("url");
        kotlin.jvm.internal.o.f(data.optString("uxinfo"), "optString(...)");
        long jOptLong = data.optLong("aid");
        kotlin.jvm.internal.o.f(data.optString("ad_posid"), "optString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdMutualCache", "id :" + j16 + " aid:" + jOptLong, null);
        try {
            JSONArray jSONArray = new JSONArray(data.optString("crt_info"));
            if (jSONArray.length() > 0) {
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                jSONObject.optString("image_url");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("card_info");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("description");
                    kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                    this.f101819f = strOptString;
                    String strOptString2 = jSONObjectOptJSONObject.optString("caption");
                    kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                    this.f101820g = strOptString2;
                }
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "id:" + ah0.v.t(this.f101817d) + " url:" + this.f101818e + " description:" + this.f101819f + " caption:" + this.f101820g + " isExposed:false";
    }
}
