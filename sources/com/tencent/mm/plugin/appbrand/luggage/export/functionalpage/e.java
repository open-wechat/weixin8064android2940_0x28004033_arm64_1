package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class e {
    public static final String a(String str, String str2) throws JSONException {
        boolean zW = true;
        try {
            String string = new JSONObject(str).getString("errMsg");
            kotlin.jvm.internal.o.f(string, "getString(...)");
            zW = true ^ wk5.i0.w(string, str2 + ':', false);
        } catch (JSONException unused) {
        }
        if (!zW) {
            return str;
        }
        String string2 = new JSONObject().put("errMsg", str2 + ':' + str).toString();
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }
}
