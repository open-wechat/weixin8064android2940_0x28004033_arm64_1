package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.wcdb.core.Database;

/* loaded from: classes8.dex */
public class j0 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84869d;

    public j0(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84869d = appBrandLauncherRecentsList;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        boolean zEquals = "single".equals(str);
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84869d;
        if (zEquals) {
            int i16 = u0Var.f264843b;
            if ((5 == i16 && appBrandLauncherRecentsList.f84773m) || 2 == i16 || 3 == i16) {
                AppBrandLauncherRecentsList.U(appBrandLauncherRecentsList, false, -1L, true);
                return;
            }
            return;
        }
        if ("batch".equals(str) && 3 == u0Var.f264843b) {
            Object obj = u0Var.f264845d;
            if ((obj instanceof Long) && ((Long) obj).longValue() == appBrandLauncherRecentsList.f84779r.get()) {
                return;
            }
            AppBrandLauncherRecentsList.U(appBrandLauncherRecentsList, false, Database.DictDefaultMatchValue, true);
        }
    }
}
