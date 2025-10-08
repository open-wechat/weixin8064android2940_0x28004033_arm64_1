package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandRuntime f79026d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f79027e;

    /* renamed from: f */
    public final /* synthetic */ int f79028f;

    /* renamed from: g */
    public final /* synthetic */ a5 f79029g;

    public z4(AppBrandRuntime appBrandRuntime, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16, a5 a5Var) {
        this.f79026d = appBrandRuntime;
        this.f79027e = t8Var;
        this.f79028f = i16;
        this.f79029g = a5Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        this.f79026d.s();
        a5 a5Var = this.f79029g;
        a5Var.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f79027e.a(this.f79028f, a5Var.u(str, jSONObject));
    }
}
