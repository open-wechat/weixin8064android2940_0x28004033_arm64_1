package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.wcdb.core.Database;

/* loaded from: classes8.dex */
public class l0 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ AppBrandLauncherRecentsList f84886d;

    public l0(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84886d = appBrandLauncherRecentsList;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if ("single".equals(str)) {
            int i16 = u0Var.f264843b;
            if (3 == i16 || 2 == i16) {
                k0 k0Var = new k0(this);
                AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84886d;
                appBrandLauncherRecentsList.S(k0Var);
                AppBrandLauncherRecentsList.U(appBrandLauncherRecentsList, true, Database.DictDefaultMatchValue, false);
            }
        }
    }
}
