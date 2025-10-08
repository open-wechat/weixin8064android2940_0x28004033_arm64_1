package com.google.android.gms.common.wrappers;

import android.content.Context;
import com.google.android.gms.common.util.PlatformVersion;

/* loaded from: classes11.dex */
public class InstantApps {
    private static Context zzaay;
    private static Boolean zzaaz;

    public static synchronized boolean isInstantApp(Context context) {
        Boolean boolValueOf;
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = zzaay;
        if (context2 != null && (bool = zzaaz) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        zzaaz = null;
        if (!PlatformVersion.isAtLeastO()) {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                zzaaz = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                boolValueOf = Boolean.FALSE;
            }
            zzaay = applicationContext;
            return zzaaz.booleanValue();
        }
        boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        zzaaz = boolValueOf;
        zzaay = applicationContext;
        return zzaaz.booleanValue();
    }
}
