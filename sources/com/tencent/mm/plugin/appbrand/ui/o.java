package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes4.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84662d;

    public o(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        this.f84662d = appBrandAuthorizeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84662d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = appBrandAuthorizeUI.F;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        appBrandAuthorizeUI.F.dismiss();
        appBrandAuthorizeUI.F = null;
    }
}
