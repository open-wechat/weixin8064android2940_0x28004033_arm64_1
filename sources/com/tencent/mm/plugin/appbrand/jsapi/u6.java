package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;

/* loaded from: classes.dex */
public class u6 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ c0 f78571d;

    /* renamed from: e */
    public final /* synthetic */ int f78572e;

    /* renamed from: f */
    public final /* synthetic */ v6 f78573f;

    public u6(v6 v6Var, c0 c0Var, int i16) {
        this.f78573f = v6Var;
        this.f78571d = c0Var;
        this.f78572e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("ret", "fail");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiKindaRequestQueryCashier", "callback ret is\uff1a%s", string);
        String strO = this.f78573f.o(string);
        int i16 = this.f78572e;
        c0 c0Var = this.f78571d;
        c0Var.a(i16, strO);
        if (bundle.getInt("closeWindow", 0) == 1) {
            c0Var.getRuntime().n();
        }
    }
}
