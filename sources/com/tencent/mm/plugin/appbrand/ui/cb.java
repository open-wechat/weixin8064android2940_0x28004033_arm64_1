package com.tencent.mm.plugin.appbrand.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes8.dex */
public final class cb implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandUserProfileAuthorizeUI f84401a;

    public cb(AppBrandUserProfileAuthorizeUI appBrandUserProfileAuthorizeUI) {
        this.f84401a = appBrandUserProfileAuthorizeUI;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        int i16 = AppBrandUserProfileAuthorizeUI.f84229r;
        AppBrandUserProfileAuthorizeUI appBrandUserProfileAuthorizeUI = this.f84401a;
        appBrandUserProfileAuthorizeUI.getClass();
        mb mbVar = new mb(appBrandUserProfileAuthorizeUI);
        nb nbVar = new nb(appBrandUserProfileAuthorizeUI, z16);
        if (z16 || appBrandUserProfileAuthorizeUI.f84233h) {
            nbVar.invoke();
            return;
        }
        appBrandUserProfileAuthorizeUI.f84233h = true;
        mc1.a aVar = mc1.b.f303835a;
        AppCompatActivity context = appBrandUserProfileAuthorizeUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        aVar.a(context, new jb(nbVar), new kb(mbVar), new lb(mbVar), appBrandUserProfileAuthorizeUI.f84239q);
    }
}
