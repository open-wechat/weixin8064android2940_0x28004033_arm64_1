package com.tencent.liteav.sdkcommon;

/* loaded from: classes14.dex */
final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final DashboardManager f28067a;

    /* renamed from: b, reason: collision with root package name */
    private final String f28068b;

    /* renamed from: c, reason: collision with root package name */
    private final String f28069c;

    private f(DashboardManager dashboardManager, String str, String str2) {
        this.f28067a = dashboardManager;
        this.f28068b = str;
        this.f28069c = str2;
    }

    public static Runnable a(DashboardManager dashboardManager, String str, String str2) {
        return new f(dashboardManager, str, str2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28067a.appendLogInternal(this.f28068b, this.f28069c);
    }
}
