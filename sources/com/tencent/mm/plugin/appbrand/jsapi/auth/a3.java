package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public class a3 implements kb1.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f3 f74940a;

    public a3(f3 f3Var) {
        this.f74940a = f3Var;
    }

    @Override // kb1.y
    public void a(int i16, ArrayList arrayList, int i17, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOperateWXData", "stev onRevMsg resultCode %d", Integer.valueOf(i16));
        f3 f3Var = this.f74940a;
        if (i16 != 1 && i16 != 2) {
            JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = f3Var.f75073e;
            jsApiOperateWXData$OperateWXDataTask.f74914g.a(jsApiOperateWXData$OperateWXDataTask.f74916i, jsApiOperateWXData$OperateWXDataTask.f74913f.o("fail auth cancel"));
            ((x2) f3Var.f75073e.f74915h).a();
            return;
        }
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask2 = f3Var.f75073e;
        jsApiOperateWXData$OperateWXDataTask2.f74918m = "operateWXDataConfirm";
        jsApiOperateWXData$OperateWXDataTask2.D = arrayList.size() > 0 ? (String) arrayList.get(0) : "";
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask3 = f3Var.f75073e;
        jsApiOperateWXData$OperateWXDataTask3.f74925r = i16;
        jsApiOperateWXData$OperateWXDataTask3.f74926s = i17;
        jsApiOperateWXData$OperateWXDataTask3.f74927t = z16;
        jsApiOperateWXData$OperateWXDataTask3.d();
        if (i16 == 2) {
            jsApiOperateWXData$OperateWXDataTask3.f74914g.a(jsApiOperateWXData$OperateWXDataTask3.f74916i, jsApiOperateWXData$OperateWXDataTask3.f74913f.o("fail auth deny"));
            ((x2) jsApiOperateWXData$OperateWXDataTask3.f74915h).a();
        }
    }
}
