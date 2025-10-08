package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public final class va implements wd1.i1 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandUserInfoAuthorizeUI f85061a;

    public va(AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI) {
        this.f85061a = appBrandUserInfoAuthorizeUI;
    }

    @Override // wd1.i1
    public void a(wd1.h1 item) {
        kotlin.jvm.internal.o.g(item, "item");
        AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI = this.f85061a;
        com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0 m0Var = appBrandUserInfoAuthorizeUI.f84226o;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("wxaUserInfoListOperationController");
            throw null;
        }
        m0Var.a(item);
        appBrandUserInfoAuthorizeUI.f84223i = item.f390668h;
    }
}
