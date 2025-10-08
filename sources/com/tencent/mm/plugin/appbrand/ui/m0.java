package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes13.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f84625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f84626e;

    public m0(n0 n0Var, boolean z16) {
        this.f84626e = n0Var;
        this.f84625d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f84625d;
        n0 n0Var = this.f84626e;
        if (z16) {
            AppBrandAuthorizeUI appBrandAuthorizeUI = n0Var.f84643c;
            int i16 = n0Var.f84641a;
            String[] strArr = AppBrandAuthorizeUI.Y;
            appBrandAuthorizeUI.g7(i16);
        } else {
            AppBrandAuthorizeUI appBrandAuthorizeUI2 = n0Var.f84643c;
            int i17 = n0Var.f84642b;
            String[] strArr2 = AppBrandAuthorizeUI.Y;
            appBrandAuthorizeUI2.g7(i17);
        }
        n0Var.f84643c.f7();
        ((com.tencent.mm.ui.base.preference.h0) n0Var.f84643c.f84085n).notifyDataSetChanged();
    }
}
