package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class z8 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f79034a;

    /* renamed from: b */
    public final /* synthetic */ int f79035b;

    /* renamed from: c */
    public final /* synthetic */ a9 f79036c;

    public z8(a9 a9Var, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16) {
        this.f79036c = a9Var;
        this.f79034a = t8Var;
        this.f79035b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        a9 a9Var = this.f79036c;
        if (i16 != a9Var.f74287g) {
            return false;
        }
        int i18 = this.f79035b;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f79034a;
        if (i17 == -1) {
            t8Var.a(i18, a9Var.o("ok"));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenCard", "view card result is ok!", null);
            return true;
        }
        if (i17 == 0) {
            t8Var.a(i18, a9Var.o("cancel"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenCard", "view card result is cancel!", null);
            return true;
        }
        t8Var.a(i18, a9Var.o("fail"));
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenCard", "view card result is fail!", null);
        return true;
    }
}
