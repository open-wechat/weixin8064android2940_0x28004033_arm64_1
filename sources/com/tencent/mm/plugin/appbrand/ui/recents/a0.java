package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.w2;
import com.tencent.mm.plugin.appbrand.appusage.x5;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84793d;

    public a0(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84793d = appBrandLauncherRecentsList;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string;
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84793d;
        m1 m1Var = appBrandLauncherRecentsList.f84775o;
        ArrayList arrayListA = h9.Na().f72027f.a(Database.DictDefaultMatchValue, 32);
        m1Var.getClass();
        int i16 = appBrandLauncherRecentsList.f84144e;
        String str = appBrandLauncherRecentsList.f84145f;
        appBrandLauncherRecentsList.C.getClass();
        ArrayList arrayListT0 = null;
        if (arrayListA.size() <= 0) {
            string = null;
        } else {
            StringBuilder sb6 = new StringBuilder();
            int i17 = 0;
            for (int i18 = 0; i18 < arrayListA.size(); i18++) {
                Object obj = arrayListA.get(i18);
                if (obj instanceof AppBrandRecentTaskInfo) {
                    i17++;
                    sb6.append(((AppBrandRecentTaskInfo) obj).f71955e);
                    if (i17 == 20 || i17 >= arrayListA.size()) {
                        break;
                    } else {
                        sb6.append(":#:");
                    }
                }
            }
            string = sb6.toString();
        }
        com.tencent.mm.plugin.appbrand.appusage.f2[] f2VarArr = com.tencent.mm.plugin.appbrand.appusage.f2.f72023d;
        com.tencent.mm.plugin.appbrand.report.s0.c(i16, "", 0, string, 0, "", str);
        if (appBrandLauncherRecentsList.f84773m) {
            arrayListT0 = new ArrayList(0);
        } else if (appBrandLauncherRecentsList.f84772i) {
            arrayListT0 = ((w2) h9.Ma(w2.class)).t0(-1, x5.ASC);
        }
        appBrandLauncherRecentsList.S(new z(this, arrayListT0, arrayListA));
        com.tencent.mm.plugin.appbrand.appusage.c1.G0().s0(appBrandLauncherRecentsList.f84779r.get(), true, appBrandLauncherRecentsList.f84778q, appBrandLauncherRecentsList.f84770J, appBrandLauncherRecentsList.K);
        appBrandLauncherRecentsList.f84781t.set(true);
    }
}
