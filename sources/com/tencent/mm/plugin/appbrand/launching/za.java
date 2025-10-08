package com.tencent.mm.plugin.appbrand.launching;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class za extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final za f80581d = new za();

    public za() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object item) {
        kotlin.jvm.internal.o.g(item, "item");
        String string = null;
        if (!(item instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) item;
        Object objOpt = jSONObject.opt("jsapi_name");
        String string2 = (objOpt == null || kotlin.jvm.internal.o.b(JSONObject.NULL, objOpt)) ? null : objOpt.toString();
        if (string2 == null || string2.length() == 0) {
            return null;
        }
        Object objOpt2 = jSONObject.opt("scope");
        if (objOpt2 != null && !kotlin.jvm.internal.o.b(JSONObject.NULL, objOpt2)) {
            string = objOpt2.toString();
        }
        int iOptInt = jSONObject.optInt("auth_status", 0);
        if (string == null) {
            string = "";
        }
        return new ya(string2, string, iOptInt);
    }
}
