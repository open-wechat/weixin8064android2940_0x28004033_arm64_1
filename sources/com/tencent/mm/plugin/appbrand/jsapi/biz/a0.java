package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75464d;

    /* renamed from: e */
    public final /* synthetic */ int f75465e;

    /* renamed from: f */
    public final /* synthetic */ f0 f75466f;

    public a0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, f0 f0Var) {
        this.f75464d = lVar;
        this.f75465e = i16;
        this.f75466f = f0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        f0 f0Var = this.f75466f;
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
        this.f75464d.a(this.f75465e, f0Var.u(str, jSONObject));
    }
}
