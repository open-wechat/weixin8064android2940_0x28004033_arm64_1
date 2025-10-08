package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class gb implements com.tencent.mm.plugin.appbrand.jsapi.auth.entity.l {

    /* renamed from: a */
    public final /* synthetic */ AppBrandUserProfileAuthorizeUI f84514a;

    public gb(AppBrandUserProfileAuthorizeUI appBrandUserProfileAuthorizeUI) {
        this.f84514a = appBrandUserProfileAuthorizeUI;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.l
    public void a(boolean z16) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f84514a.f84236n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.l
    public void onStart() {
        AppBrandUserProfileAuthorizeUI appBrandUserProfileAuthorizeUI = this.f84514a;
        if (appBrandUserProfileAuthorizeUI.f84236n == null) {
            appBrandUserProfileAuthorizeUI.f84236n = tw4.e1.O(appBrandUserProfileAuthorizeUI.getContext(), appBrandUserProfileAuthorizeUI.getString(R.string.yv), 3, appBrandUserProfileAuthorizeUI.getString(R.string.a4p), true, false, fb.f84488d);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = appBrandUserProfileAuthorizeUI.f84236n;
        if (r3Var != null) {
            r3Var.show();
        }
    }
}
