package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class v implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75503d;

    /* renamed from: e */
    public final /* synthetic */ int f75504e;

    /* renamed from: f */
    public final /* synthetic */ f0 f75505f;

    public v(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, f0 f0Var) {
        this.f75503d = lVar;
        this.f75504e = i16;
        this.f75505f = f0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        f0 f0Var = this.f75505f;
        f0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f75503d.a(this.f75504e, f0Var.u(str, jSONObject));
    }
}
