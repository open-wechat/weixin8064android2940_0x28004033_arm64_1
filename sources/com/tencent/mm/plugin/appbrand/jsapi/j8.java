package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;

/* loaded from: classes.dex */
public class j8 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f76542d;

    /* renamed from: e */
    public final /* synthetic */ int f76543e;

    /* renamed from: f */
    public final /* synthetic */ m8 f76544f;

    public j8(m8 m8Var, com.tencent.mm.plugin.appbrand.y yVar, int i16) {
        this.f76544f = m8Var;
        this.f76542d = yVar;
        this.f76543e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        m8 m8Var = this.f76544f;
        int i16 = this.f76543e;
        com.tencent.mm.plugin.appbrand.y yVar = this.f76542d;
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOfflineUserBindQuery", "onCallback\uff0cdata == null", null);
            yVar.a(i16, m8Var.o("fail"));
        } else {
            String string = bundle.getString("errMsg", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOfflineUserBindQuery", "onCallback\uff0cresult \uff1a%s", string);
            yVar.a(i16, m8Var.o(string));
        }
    }
}
