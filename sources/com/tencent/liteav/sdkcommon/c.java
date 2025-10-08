package com.tencent.liteav.sdkcommon;

/* loaded from: classes14.dex */
final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final DashboardManager f28061a;

    /* renamed from: b, reason: collision with root package name */
    private final String f28062b;

    private c(DashboardManager dashboardManager, String str) {
        this.f28061a = dashboardManager;
        this.f28062b = str;
    }

    public static Runnable a(DashboardManager dashboardManager, String str) {
        return new c(dashboardManager, str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28061a.removeDashboardInternal(this.f28062b);
    }
}
