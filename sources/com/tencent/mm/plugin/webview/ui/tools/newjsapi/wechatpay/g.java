package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import i40.f0;

/* loaded from: classes.dex */
public final class g implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176488a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f176489b;

    public g(gj4.j jVar, y2 y2Var) {
        this.f176488a = jVar;
        this.f176489b = y2Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("MicroMsg.JsApiRequestMedicalInsurancePay", "start liteApp fail", null);
        gj4.g gVar = this.f176488a.f247399d;
        y2 y2Var = this.f176489b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.JsApiRequestMedicalInsurancePay", "start liteApp success", null);
    }
}
