package com.tencent.liteav.sdkcommon;

/* loaded from: classes14.dex */
final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final DashboardManager f28059a;

    /* renamed from: b, reason: collision with root package name */
    private final String f28060b;

    private b(DashboardManager dashboardManager, String str) {
        this.f28059a = dashboardManager;
        this.f28060b = str;
    }

    public static Runnable a(DashboardManager dashboardManager, String str) {
        return new b(dashboardManager, str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28059a.addDashboardInternal(this.f28060b);
    }
}
