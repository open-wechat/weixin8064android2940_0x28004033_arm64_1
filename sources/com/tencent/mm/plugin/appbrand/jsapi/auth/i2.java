package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public class i2 implements wd1.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2 f75122a;

    public i2(j2 j2Var) {
        this.f75122a = j2Var;
    }

    @Override // wd1.f
    public void a(int i16, ArrayList arrayList) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "stev onRevMsg resultCode %d", Integer.valueOf(i16));
        j2 j2Var = this.f75122a;
        if (i16 != 1 && i16 != 2) {
            JsApiLogin$LoginTask jsApiLogin$LoginTask = j2Var.f75134e;
            jsApiLogin$LoginTask.f74893f.D(jsApiLogin$LoginTask.f74894g, jsApiLogin$LoginTask.f74896i, "fail auth cancel", f51.f.f225955j);
            ((g2) j2Var.f75134e.f74895h).a();
            return;
        }
        JsApiLogin$LoginTask jsApiLogin$LoginTask2 = j2Var.f75134e;
        jsApiLogin$LoginTask2.f74899o = "loginConfirm";
        jsApiLogin$LoginTask2.f74898n = arrayList;
        jsApiLogin$LoginTask2.f74905u = i16;
        jsApiLogin$LoginTask2.d();
        if (i16 == 2) {
            JsApiLogin$LoginTask jsApiLogin$LoginTask3 = j2Var.f75134e;
            jsApiLogin$LoginTask3.f74893f.D(jsApiLogin$LoginTask3.f74894g, jsApiLogin$LoginTask3.f74896i, "fail auth deny", f51.f.f225954i);
            ((g2) j2Var.f75134e.f74895h).a();
        }
    }
}
