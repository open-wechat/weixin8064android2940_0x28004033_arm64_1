package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public class x2 implements o {

    /* renamed from: d */
    public final /* synthetic */ o f75314d;

    /* renamed from: e */
    public final /* synthetic */ JsApiOperateWXData$OperateWXDataTask f75315e;

    public x2(JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask, o oVar) {
        this.f75315e = jsApiOperateWXData$OperateWXDataTask;
        this.f75314d = oVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.o
    public void a() {
        this.f75314d.a();
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = this.f75315e;
        com.tencent.mm.plugin.appbrand.y yVar = jsApiOperateWXData$OperateWXDataTask.f74914g;
        if (yVar != null && yVar.getRuntime() != null) {
            jsApiOperateWXData$OperateWXDataTask.f74914g.getRuntime().Z3(jsApiOperateWXData$OperateWXDataTask);
        }
        jsApiOperateWXData$OperateWXDataTask.r();
    }
}
