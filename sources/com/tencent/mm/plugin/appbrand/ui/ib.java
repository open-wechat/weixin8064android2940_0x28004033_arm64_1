package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public final class ib implements wd1.i1 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandUserProfileAuthorizeUI f84560a;

    public ib(AppBrandUserProfileAuthorizeUI appBrandUserProfileAuthorizeUI) {
        this.f84560a = appBrandUserProfileAuthorizeUI;
    }

    @Override // wd1.i1
    public void a(wd1.h1 item) {
        kotlin.jvm.internal.o.g(item, "item");
        AppBrandUserProfileAuthorizeUI appBrandUserProfileAuthorizeUI = this.f84560a;
        com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0 m0Var = appBrandUserProfileAuthorizeUI.f84237o;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("wxaUserInfoListOperationController");
            throw null;
        }
        m0Var.a(item);
        appBrandUserProfileAuthorizeUI.f84234i = item.f390668h;
    }
}
