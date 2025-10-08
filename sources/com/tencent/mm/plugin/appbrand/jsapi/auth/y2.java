package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public class y2 implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z2 f75330a;

    public y2(z2 z2Var) {
        this.f75330a = z2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.b0
    public void a(String str) {
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = this.f75330a.f75343a;
        jsApiOperateWXData$OperateWXDataTask.f74931x = str;
        jsApiOperateWXData$OperateWXDataTask.c();
    }
}
