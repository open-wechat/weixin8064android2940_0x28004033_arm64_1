package com.tencent.mm.plugin.appbrand.ui;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e4 implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f84446d;

    /* renamed from: e, reason: collision with root package name */
    public final String f84447e;

    /* renamed from: f, reason: collision with root package name */
    public final String f84448f;

    /* renamed from: g, reason: collision with root package name */
    public final List f84449g;

    public e4(String str, String str2, String str3, List list) {
        this.f84446d = str;
        this.f84447e = str2;
        this.f84448f = str3;
        this.f84449g = list;
    }

    @Override // j11.p0
    public String a() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.f84446d;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            jSONObject.put("appId", str);
            jSONObject.put("iconUrl", this.f84447e);
            jSONObject.put("nickName", this.f84448f);
            List list = this.f84449g;
            if (list != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject.put("messageList", jSONArray);
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandEmployeeRelationExtraData", e16, "", new Object[0]);
            return "{}";
        }
    }
}
