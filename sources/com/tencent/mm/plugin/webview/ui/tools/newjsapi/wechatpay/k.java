package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import i40.f0;

/* loaded from: classes.dex */
public final class k implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176493a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f176494b;

    public k(gj4.j jVar, y2 y2Var) {
        this.f176493a = jVar;
        this.f176494b = y2Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("MicroMsg.JsApiRequestMerchantTransfer", "start liteApp fail", null);
        gj4.g gVar = this.f176493a.f247399d;
        y2 y2Var = this.f176494b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.JsApiRequestMerchantTransfer", "start liteApp success", null);
    }
}
