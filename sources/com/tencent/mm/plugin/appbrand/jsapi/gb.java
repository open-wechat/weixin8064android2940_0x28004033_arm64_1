package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f76471d;

    /* renamed from: e */
    public final /* synthetic */ int f76472e;

    /* renamed from: f */
    public final /* synthetic */ hb f76473f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, hb hbVar) {
        super(0);
        this.f76471d = c0Var;
        this.f76472e = i16;
        this.f76473f = hbVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        hb hbVar = this.f76473f;
        hbVar.getClass();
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
        this.f76471d.a(this.f76472e, hbVar.u(str, jSONObject));
        return oh5.f0.f319900a;
    }
}
