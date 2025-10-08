package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.errno.AppBrandErrorInfoParcelable;

/* loaded from: classes8.dex */
public class h2 implements n2 {

    /* renamed from: a */
    public final /* synthetic */ JsApiLogin$LoginTask f75104a;

    public h2(JsApiLogin$LoginTask jsApiLogin$LoginTask) {
        this.f75104a = jsApiLogin$LoginTask;
    }

    public void a(int i16, String str, AppBrandErrorInfoParcelable appBrandErrorInfoParcelable) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "onFailure errorCode:%d errorMsg:%s errorInfo:%s!", Integer.valueOf(i16), str, appBrandErrorInfoParcelable);
        JsApiLogin$LoginTask jsApiLogin$LoginTask = this.f75104a;
        jsApiLogin$LoginTask.f74902r = "fail";
        jsApiLogin$LoginTask.C = i16;
        jsApiLogin$LoginTask.D = str;
        jsApiLogin$LoginTask.E = appBrandErrorInfoParcelable;
        jsApiLogin$LoginTask.c();
    }
}
