package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.w2;
import h21.q3;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f84945d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f84946e;

    /* renamed from: f */
    public final /* synthetic */ a0 f84947f;

    public z(a0 a0Var, ArrayList arrayList, ArrayList arrayList2) {
        this.f84947f = a0Var;
        this.f84945d = arrayList;
        this.f84946e = arrayList2;
    }

    @Override // java.lang.Runnable
    public void run() {
        a0 a0Var = this.f84947f;
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = a0Var.f84793d;
        int i16 = AppBrandLauncherRecentsList.f84769y0;
        appBrandLauncherRecentsList.getClass();
        q3 q3VarF = q3.f();
        com.tencent.mm.sdk.platformtools.q3 q3Var = appBrandLauncherRecentsList.A;
        q3VarF.f258216d.add(q3Var.getSerial(), appBrandLauncherRecentsList.W);
        h9.Na().add(q3Var.getSerial(), appBrandLauncherRecentsList.V);
        if (appBrandLauncherRecentsList.f84772i) {
            ((w2) h9.Ma(w2.class)).add(q3Var.getSerial(), appBrandLauncherRecentsList.U);
        }
        appBrandLauncherRecentsList.f84776p.add(q3Var.getSerial(), appBrandLauncherRecentsList.X);
        AppBrandLauncherRecentsList.V(a0Var.f84793d, this.f84945d, this.f84946e, false);
    }
}
