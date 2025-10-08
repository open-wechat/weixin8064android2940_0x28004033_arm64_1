package com.tencent.mm.plugin.appbrand.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes8.dex */
public final class pa implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandUserInfoAuthorizeUI f84699a;

    public pa(AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI) {
        this.f84699a = appBrandUserInfoAuthorizeUI;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        int i16 = AppBrandUserInfoAuthorizeUI.f84218r;
        AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI = this.f84699a;
        appBrandUserInfoAuthorizeUI.getClass();
        za zaVar = new za(appBrandUserInfoAuthorizeUI);
        ab abVar = new ab(appBrandUserInfoAuthorizeUI, z16);
        if (z16 || appBrandUserInfoAuthorizeUI.f84222h) {
            abVar.invoke();
            return;
        }
        appBrandUserInfoAuthorizeUI.f84222h = true;
        mc1.a aVar = mc1.b.f303835a;
        AppCompatActivity context = appBrandUserInfoAuthorizeUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        aVar.a(context, new wa(abVar), new xa(zaVar), new ya(zaVar), appBrandUserInfoAuthorizeUI.f84228q);
    }
}
