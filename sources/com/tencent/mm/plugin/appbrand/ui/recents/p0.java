package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.x5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes8.dex */
public class p0 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84908d;

    public p0(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84908d = appBrandLauncherRecentsList;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84908d;
        try {
            Object obj = u0Var.f264845d;
            if (obj == null || !(obj instanceof Long)) {
                return;
            }
            AtomicLong atomicLong = appBrandLauncherRecentsList.f84779r;
            r0 r0Var = appBrandLauncherRecentsList.B;
            long j16 = atomicLong.get();
            long j17 = appBrandLauncherRecentsList.f84780s.get();
            Object obj2 = u0Var.f264845d;
            boolean zEquals = obj2.equals(Long.valueOf(j16));
            AtomicLong atomicLong2 = appBrandLauncherRecentsList.f84782u;
            ArrayList arrayListA = zEquals ? h9.Na().f72027f.a(Database.DictDefaultMatchValue, 32) : h9.Na().f72027f.a(atomicLong2.get(), 32);
            if (!x8.L0(arrayListA)) {
                atomicLong2.set(((AppBrandRecentTaskInfo) arrayListA.get(arrayListA.size() - 1)).C);
            }
            appBrandLauncherRecentsList.f84775o.getClass();
            if (u0Var.f264845d.equals(Long.valueOf(j16))) {
                appBrandLauncherRecentsList.S(new n0(this, appBrandLauncherRecentsList.f84773m ? new ArrayList(0) : appBrandLauncherRecentsList.f84772i ? h9.Ka().t0(-1, x5.ASC) : null, arrayListA));
            } else if (u0Var.f264845d.equals(Long.valueOf(j17))) {
                int i16 = r0.f84913b;
                r0Var.a();
                r0Var.sendMessage(r0Var.obtainMessage(1, new o0(this, arrayListA)));
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandLauncherRecentsList", "onPagingDataBack e %s", e16);
        }
    }
}
