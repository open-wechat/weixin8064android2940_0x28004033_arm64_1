package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.w2;

/* loaded from: classes8.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandRecentTaskInfo f84807d;

    /* renamed from: e */
    public final /* synthetic */ int f84808e;

    /* renamed from: f */
    public final /* synthetic */ String f84809f;

    public b1(c1 c1Var, AppBrandRecentTaskInfo appBrandRecentTaskInfo, int i16, String str) {
        this.f84807d = appBrandRecentTaskInfo;
        this.f84808e = i16;
        this.f84809f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        w2 w2Var = (w2) h9.Ma(w2.class);
        AppBrandRecentTaskInfo appBrandRecentTaskInfo = this.f84807d;
        w2Var.O0(appBrandRecentTaskInfo.f71948w, appBrandRecentTaskInfo.A, true);
        com.tencent.mm.plugin.appbrand.report.v0.b(appBrandRecentTaskInfo, 7, this.f84808e, this.f84809f);
    }
}
