package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class ta implements com.tencent.mm.plugin.appbrand.jsapi.auth.entity.l {

    /* renamed from: a */
    public final /* synthetic */ AppBrandUserInfoAuthorizeUI f85003a;

    public ta(AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI) {
        this.f85003a = appBrandUserInfoAuthorizeUI;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.l
    public void a(boolean z16) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f85003a.f84225n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.l
    public void onStart() {
        AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI = this.f85003a;
        if (appBrandUserInfoAuthorizeUI.f84225n == null) {
            appBrandUserInfoAuthorizeUI.f84225n = tw4.e1.O(appBrandUserInfoAuthorizeUI.getContext(), appBrandUserInfoAuthorizeUI.getString(R.string.yv), 3, appBrandUserInfoAuthorizeUI.getString(R.string.a4p), true, false, sa.f84987d);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = appBrandUserInfoAuthorizeUI.f84225n;
        if (r3Var != null) {
            r3Var.show();
        }
    }
}
