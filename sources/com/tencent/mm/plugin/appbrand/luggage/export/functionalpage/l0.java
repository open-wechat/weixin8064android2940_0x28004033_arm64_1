package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l0 implements w {

    /* renamed from: a, reason: collision with root package name */
    public final t f80758a;

    /* renamed from: b, reason: collision with root package name */
    public WechatNativeExtraDataInvokeFunctionalPage f80759b;

    /* renamed from: c, reason: collision with root package name */
    public final int f80760c;

    public l0(t runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f80758a = runtime;
        this.f80760c = hashCode() & 65535;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.x, com.tencent.mm.plugin.appbrand.y] */
    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.w
    public void a(String invokeData) {
        x xVarG2;
        kotlin.jvm.internal.o.g(invokeData, "invokeData");
        m2.j("MicroMsg.AppBrand.FunctionalAPIInvokeManager.NewSDKInvokeProcess", "performInvoke with instance(" + hashCode() + ") callbackId(" + this.f80760c + ") appId(" + this.f80758a.f70470m + ") data(" + invokeData + ')', null);
        WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage = new WechatNativeExtraDataInvokeFunctionalPage(null, null, null, null, false, 0, null, null, null, null, null, 0, null, null, 16383, null);
        wechatNativeExtraDataInvokeFunctionalPage.b(new JSONObject(invokeData));
        this.f80759b = wechatNativeExtraDataInvokeFunctionalPage;
        String str = wechatNativeExtraDataInvokeFunctionalPage.f80661e;
        String str2 = wechatNativeExtraDataInvokeFunctionalPage.f80662f;
        String str3 = wechatNativeExtraDataInvokeFunctionalPage.f80668o;
        String str4 = wechatNativeExtraDataInvokeFunctionalPage.f80672s;
        if (str4 != null) {
            n nVarG2 = this.f80758a.g2();
            kotlin.jvm.internal.o.d(nVarG2);
            nVarG2.L1(str4);
        }
        WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage2 = this.f80759b;
        if (wechatNativeExtraDataInvokeFunctionalPage2 == null) {
            kotlin.jvm.internal.o.o("newSdkInvokeArgs");
            throw null;
        }
        if (wechatNativeExtraDataInvokeFunctionalPage2.f80673t != null) {
            kotlin.jvm.internal.o.d(this.f80758a.g2());
        }
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0)) {
                WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage3 = this.f80759b;
                if (wechatNativeExtraDataInvokeFunctionalPage3 == null) {
                    kotlin.jvm.internal.o.o("newSdkInvokeArgs");
                    throw null;
                }
                if (wechatNativeExtraDataInvokeFunctionalPage3.f80664h) {
                    if (((com.tencent.mm.plugin.appbrand.service.c0) this.f80758a.f70473p).t(str) != null) {
                        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f80758a.f70473p;
                        kotlin.jvm.internal.o.e(c0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.FunctionalAppService");
                        xVarG2 = (f) c0Var;
                    } else {
                        n nVarG22 = this.f80758a.g2();
                        kotlin.jvm.internal.o.d(nVarG22);
                        if (nVarG22.t(str) != null) {
                            xVarG2 = this.f80758a.g2();
                            kotlin.jvm.internal.o.e(xVarG2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.FunctionalPageView");
                        } else {
                            com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = (com.tencent.mm.plugin.appbrand.service.c0) this.f80758a.f70473p;
                            kotlin.jvm.internal.o.e(c0Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.FunctionalAppService");
                            xVarG2 = (f) c0Var2;
                        }
                    }
                } else {
                    if (wechatNativeExtraDataInvokeFunctionalPage3 == null) {
                        kotlin.jvm.internal.o.o("newSdkInvokeArgs");
                        throw null;
                    }
                    String str5 = wechatNativeExtraDataInvokeFunctionalPage3.f80663g;
                    if (kotlin.jvm.internal.o.b(str5, "appservice")) {
                        com.tencent.mm.plugin.appbrand.service.c0 c0Var3 = (com.tencent.mm.plugin.appbrand.service.c0) this.f80758a.f70473p;
                        kotlin.jvm.internal.o.e(c0Var3, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.FunctionalAppService");
                        xVarG2 = (f) c0Var3;
                    } else {
                        if (!kotlin.jvm.internal.o.b(str5, "webview")) {
                            d(str3, e.a("fail invalid jsapiType", str));
                            throw new RuntimeException();
                        }
                        p5 pageView = this.f80758a.d0().getPageView();
                        kotlin.jvm.internal.o.e(pageView, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.FunctionalPageView");
                        xVarG2 = (n) pageView;
                    }
                }
                ?? r66 = xVarG2;
                k0 k0Var = new k0(r66, str, str2, this);
                WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage4 = this.f80759b;
                if (wechatNativeExtraDataInvokeFunctionalPage4 == null) {
                    kotlin.jvm.internal.o.o("newSdkInvokeArgs");
                    throw null;
                }
                if (3 == wechatNativeExtraDataInvokeFunctionalPage4.f80665i) {
                    kb1.t.c(new kb1.a0(r66, str, null, null, this.f80760c), new j0(k0Var, this, str3, str));
                    return;
                } else {
                    k0Var.invoke();
                    return;
                }
            }
        }
        d(str3, "fail invalid args");
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.w
    public void b(x component, int i16, String callbackStr) {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(callbackStr, "callbackStr");
        m2.j("MicroMsg.AppBrand.FunctionalAPIInvokeManager.NewSDKInvokeProcess", "onPayAheadCallback, instance(" + hashCode() + ", callbackId(" + i16 + "), callbackStr(" + callbackStr + ')', null);
        WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage = this.f80759b;
        if (wechatNativeExtraDataInvokeFunctionalPage != null) {
            df0.a.c(new NewSDKInvokeProcess$NewSdkInvokeBackData(wechatNativeExtraDataInvokeFunctionalPage, callbackStr), i0.f80693d, null, 4, null);
        } else {
            kotlin.jvm.internal.o.o("newSdkInvokeArgs");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.w
    public void c(x component, int i16, String data) {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.AppBrand.FunctionalAPIInvokeManager.NewSDKInvokeProcess", "onCallback, instance(" + hashCode() + ", callbackId(" + i16 + "), data(" + data + ')', null);
        if (this.f80760c == i16) {
            WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage = this.f80759b;
            if (wechatNativeExtraDataInvokeFunctionalPage != null) {
                d(wechatNativeExtraDataInvokeFunctionalPage.f80668o, data);
            } else {
                kotlin.jvm.internal.o.o("newSdkInvokeArgs");
                throw null;
            }
        }
    }

    public final void d(String str, String str2) {
        m2.j("MicroMsg.AppBrand.FunctionalAPIInvokeManager.NewSDKInvokeProcess", "navigateBack, instance(" + hashCode() + ", invokeResult(" + str2 + ')', null);
        this.f80758a.g1(new d0(this));
        WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage = this.f80759b;
        if (wechatNativeExtraDataInvokeFunctionalPage != null) {
            df0.a.b(new NewSDKInvokeProcess$NewSdkInvokeBackData(wechatNativeExtraDataInvokeFunctionalPage, str2), g0.f80689d, new h0(this));
        } else {
            kotlin.jvm.internal.o.o("newSdkInvokeArgs");
            throw null;
        }
    }
}
