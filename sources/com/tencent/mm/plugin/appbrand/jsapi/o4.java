package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o4 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ l f77583d;

    /* renamed from: e */
    public final /* synthetic */ int f77584e;

    /* renamed from: f */
    public final /* synthetic */ p4 f77585f;

    public o4(l lVar, int i16, p4 p4Var) {
        this.f77583d = lVar;
        this.f77584e = i16;
        this.f77585f = p4Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        p4 p4Var = this.f77585f;
        int i16 = this.f77584e;
        l lVar = this.f77583d;
        JSONObject jSONObject = null;
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCheckStrangerIsFriend", "onCallback\uff0cdata == null", null);
            lVar.a(i16, p4Var.o("fail data == null "));
        } else {
            try {
                jSONObject = new JSONObject(bundle.getString("resJo", ""));
            } catch (Throwable unused) {
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCheckStrangerIsFriend", "onCallback\uff0cresult \uff1a%s", jSONObject);
            lVar.a(i16, p4Var.s("ok", jSONObject));
        }
    }
}
