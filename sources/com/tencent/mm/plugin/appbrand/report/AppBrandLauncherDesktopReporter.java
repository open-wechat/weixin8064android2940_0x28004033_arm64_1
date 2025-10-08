package com.tencent.mm.plugin.appbrand.report;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0004\u001a\u00020\u0002H\u0007J\b\u0010\u0005\u001a\u00020\u0002H\u0007J\b\u0010\u0006\u001a\u00020\u0002H\u0007\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/report/AppBrandLauncherDesktopReporter;", "Landroidx/lifecycle/x;", "Loh5/f0;", "onDestroy", "onCreate", "onStop", "onResume", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class AppBrandLauncherDesktopReporter implements androidx.lifecycle.x {

    /* renamed from: d */
    public long f82696d;

    /* renamed from: e */
    public long f82697e;

    /* renamed from: f */
    public final Set f82698f = new LinkedHashSet();

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_CREATE)
    public final void onCreate() {
        this.f82696d = System.currentTimeMillis();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19468, 1, "", "", "", "", "", Long.valueOf(this.f82696d));
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
    public final void onDestroy() {
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
    public final void onResume() {
        this.f82697e = System.currentTimeMillis();
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_STOP)
    public final void onStop() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f82697e;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(19468, 8, "", Long.valueOf(jCurrentTimeMillis), "", "", Long.valueOf(this.f82696d));
        Set set = this.f82698f;
        g0Var.c(19468, 7, "", "", "", "", Integer.valueOf(set.size()), Long.valueOf(this.f82696d));
        set.clear();
    }
}
