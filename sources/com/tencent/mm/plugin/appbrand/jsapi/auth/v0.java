package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public class v0 implements d1 {

    /* renamed from: a */
    public final /* synthetic */ JsApiAuthorize$AuthorizeTask f75293a;

    public v0(JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask) {
        this.f75293a = jsApiAuthorize$AuthorizeTask;
    }

    public void a(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "onFailure !", null);
        JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask = this.f75293a;
        jsApiAuthorize$AuthorizeTask.f74876r = "fail";
        jsApiAuthorize$AuthorizeTask.K = i16;
        jsApiAuthorize$AuthorizeTask.L = str;
        jsApiAuthorize$AuthorizeTask.c();
    }
}
