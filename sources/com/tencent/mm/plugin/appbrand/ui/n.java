package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84640d;

    public n(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        this.f84640d = appBrandAuthorizeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84640d;
        if (appBrandAuthorizeUI.F == null) {
            appBrandAuthorizeUI.F = tw4.e1.O(appBrandAuthorizeUI.getContext(), appBrandAuthorizeUI.getString(R.string.f46545yv), 3, appBrandAuthorizeUI.getString(R.string.a4q), true, false, new m(this));
        }
    }
}
