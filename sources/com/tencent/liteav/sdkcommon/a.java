package com.tencent.liteav.sdkcommon;

/* loaded from: classes14.dex */
final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final DashboardManager f28057a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f28058b;

    private a(DashboardManager dashboardManager, boolean z16) {
        this.f28057a = dashboardManager;
        this.f28058b = z16;
    }

    public static Runnable a(DashboardManager dashboardManager, boolean z16) {
        return new a(dashboardManager, z16);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28057a.showDashboardInternal(this.f28058b);
    }
}
