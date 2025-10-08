package com.tencent.liteav.sdkcommon;

/* loaded from: classes14.dex */
final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final DashboardManager f28064a;

    /* renamed from: b, reason: collision with root package name */
    private final String f28065b;

    /* renamed from: c, reason: collision with root package name */
    private final String f28066c;

    private e(DashboardManager dashboardManager, String str, String str2) {
        this.f28064a = dashboardManager;
        this.f28065b = str;
        this.f28066c = str2;
    }

    public static Runnable a(DashboardManager dashboardManager, String str, String str2) {
        return new e(dashboardManager, str, str2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28064a.setStatusInternal(this.f28065b, this.f28066c);
    }
}
