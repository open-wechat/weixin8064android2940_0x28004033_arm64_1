package com.tencent.mm.app;

import android.content.pm.IPackageStatsObserver;
import android.content.pm.PackageStats;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes11.dex */
public class u3 extends IPackageStatsObserver.Stub {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f4 f51210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f51211e;

    public u3(f4 f4Var, CountDownLatch countDownLatch) {
        this.f51210d = f4Var;
        this.f51211e = countDownLatch;
    }

    @Override // android.content.pm.IPackageStatsObserver
    public void onGetStatsCompleted(PackageStats packageStats, boolean z16) {
        CountDownLatch countDownLatch = this.f51211e;
        if (packageStats != null) {
            try {
                f4 f4Var = this.f51210d;
                f4Var.f50755e = packageStats.cacheSize;
                f4Var.f50756f = packageStats.dataSize;
                f4Var.f50757g = packageStats.codeSize;
            } catch (Throwable unused) {
            }
        }
        try {
            countDownLatch.countDown();
        } catch (Throwable unused2) {
        }
    }
}
