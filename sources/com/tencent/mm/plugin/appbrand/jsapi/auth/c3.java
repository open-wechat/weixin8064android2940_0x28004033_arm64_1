package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes8.dex */
public class c3 implements com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kb1.z f74959a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f3 f74960b;

    public c3(f3 f3Var, kb1.z zVar) {
        this.f74960b = f3Var;
        this.f74959a = zVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public void a(com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m mVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOperateWXData", "[onCreateUserActionUpdate] action=" + mVar, null);
        this.f74960b.f75073e.f74928u = mVar.f75053d;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public void b(List list) {
        this.f74959a.setSelectListItem(list);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public void c(boolean z16, boolean z17, String str, String str2, com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o oVar) {
        f3 f3Var = this.f74960b;
        kb1.z zVar = this.f74959a;
        if (!z16 && !z17) {
            zVar.setFunctionButtonText(str2);
            zVar.setFunctionButtonTextColor(f3Var.f75073e.f74914g.getF139119d().getResources().getColor(R.color.f36137vo));
            JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = f3Var.f75073e;
            jsApiOperateWXData$OperateWXDataTask.getClass();
            zVar.setFunctionButtonOnClickListener(new g3(jsApiOperateWXData$OperateWXDataTask, oVar));
            return;
        }
        if (z16) {
            zVar.setFunctionButtonText("");
        } else {
            zVar.setFunctionButtonText(str);
            zVar.setFunctionButtonTextColor(f3Var.f75073e.f74914g.getF139119d().getResources().getColor(R.color.BW_0_Alpha_0_3));
        }
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask2 = f3Var.f75073e;
        com.tencent.mm.sdk.platformtools.r4 r4Var = JsApiOperateWXData$OperateWXDataTask.f74911q1;
        jsApiOperateWXData$OperateWXDataTask2.getClass();
        zVar.setFunctionButtonOnClickListener(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public String getAppId() {
        return this.f74960b.f75073e.f74933y;
    }
}
