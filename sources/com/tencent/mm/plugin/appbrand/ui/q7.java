package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes3.dex */
public final class q7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandStorageUsageUI f84734d;

    public q7(AppBrandStorageUsageUI appBrandStorageUsageUI) {
        this.f84734d = appBrandStorageUsageUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f84734d.e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
