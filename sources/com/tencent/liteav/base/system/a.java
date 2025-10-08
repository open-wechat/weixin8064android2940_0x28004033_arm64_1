package com.tencent.liteav.base.system;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.util.r;

/* loaded from: classes14.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final r<PackageInfo> f27931a = new r<>(b.a());

    public static String a() {
        PackageInfo packageInfoA = f27931a.a();
        return packageInfoA == null ? "" : packageInfoA.packageName;
    }

    public static String b() {
        PackageInfo packageInfoA;
        Context applicationContext = ContextUtils.getApplicationContext();
        return (applicationContext == null || (packageInfoA = f27931a.a()) == null) ? "" : applicationContext.getPackageManager().getApplicationLabel(packageInfoA.applicationInfo).toString();
    }

    public static String c() {
        PackageInfo packageInfoA = f27931a.a();
        return packageInfoA == null ? "" : packageInfoA.versionName;
    }

    public static /* synthetic */ PackageInfo d() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        return applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0);
    }
}
