package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.w2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandRecentTaskInfo f84794d;

    /* renamed from: e */
    public final /* synthetic */ int f84795e;

    /* renamed from: f */
    public final /* synthetic */ String f84796f;

    /* renamed from: g */
    public final /* synthetic */ c1 f84797g;

    public a1(c1 c1Var, AppBrandRecentTaskInfo appBrandRecentTaskInfo, int i16, String str) {
        this.f84797g = c1Var;
        this.f84794d = appBrandRecentTaskInfo;
        this.f84795e = i16;
        this.f84796f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        AppBrandRecentTaskInfo appBrandRecentTaskInfo = this.f84794d;
        boolean z16 = appBrandRecentTaskInfo.B;
        int i17 = appBrandRecentTaskInfo.A;
        String str = appBrandRecentTaskInfo.f71948w;
        c1 c1Var = this.f84797g;
        if (z16) {
            ((w2) h9.Ma(w2.class)).O0(str, i17, true);
            AppBrandLauncherRecentsList appBrandLauncherRecentsList = c1Var.f84825p;
            if (!appBrandLauncherRecentsList.f84773m && appBrandLauncherRecentsList.f84772i) {
                h9.Na().e0(appBrandRecentTaskInfo.f71948w, appBrandRecentTaskInfo.A, false, 0, 2, null, false);
            }
            c1Var.f84825p.P(new z0(this));
            i16 = 7;
        } else {
            int iE0 = ((w2) h9.Ma(w2.class)).e0(str, i17, true);
            if (iE0 == -2) {
                c1Var.f84825p.S(new x0(this));
                return;
            } else if (iE0 == -1) {
                m2.e("MicroMsg.AppBrandLauncherRecentsList", "addStarApp, username %s, type %d, fatal", str, Integer.valueOf(i17));
                return;
            } else {
                c1Var.f84825p.P(new y0(this));
                i16 = 6;
            }
        }
        com.tencent.mm.plugin.appbrand.report.v0.b(appBrandRecentTaskInfo, i16, this.f84795e, this.f84796f);
    }
}
