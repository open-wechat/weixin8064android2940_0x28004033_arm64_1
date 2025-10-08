package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f76070a;

    public m(j0 j0Var) {
        this.f76070a = j0Var;
    }

    public String a(JSONObject jSONObject) throws JSONException {
        j0 j0Var = this.f76070a;
        j0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("errno", 4);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        String strU = j0Var.u(str, jSONObject);
        kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
        return strU;
    }
}
