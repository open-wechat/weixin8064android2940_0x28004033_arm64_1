package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.zz6;

/* loaded from: classes4.dex */
public class h6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f76498a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76499b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i6 f76500c;

    public h6(i6 i6Var, l lVar, int i16) {
        this.f76500c = i6Var;
        this.f76498a = lVar;
        this.f76499b = i16;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        zz6 zz6Var = (zz6) obj;
        i6 i6Var = this.f76500c;
        int i16 = this.f76499b;
        l lVar = this.f76498a;
        if (zz6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetSetting", "WxaAppGetAuthInfoReq cgi failed, null response", null);
            lVar.a(i16, i6Var.o("fail:cgi fail"));
        } else {
            int i17 = zz6Var.BaseResponse.f403044d;
            if (i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetSetting", "WxaAppGetAuthInfoReq cgi failed, errCode = %d, errMsg = %s", Integer.valueOf(i17), zz6Var.BaseResponse.f403045e);
                lVar.a(i16, i6Var.o("fail:cgi fail"));
            } else {
                try {
                    LinkedList linkedList = zz6Var.f416531e;
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        wq4.ya yaVar = (wq4.ya) it.next();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("scope", yaVar.f415023d);
                            jSONObject.put("state", yaVar.f415025f);
                            jSONObject.put("desc", yaVar.f415024e);
                            jSONArray.put(jSONObject);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetSetting", "parse json failed : %s", e16.getMessage());
                        }
                    }
                    String string = jSONArray.toString();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("errMsg", "getSetting:ok");
                        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        if (string == null) {
                            string = "";
                        }
                        jSONObject2.put("authSetting", new JSONArray(string));
                        lVar.a(i16, jSONObject2.toString());
                    } catch (JSONException e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiGetSetting", e17, "set json error!", new Object[0]);
                        lVar.a(i16, i6Var.o("fail:resp invalid"));
                        return null;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }
}
