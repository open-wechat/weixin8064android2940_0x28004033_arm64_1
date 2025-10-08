package com.tencent.luggage.sdk.processes;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class e {
    public e(kotlin.jvm.internal.i iVar) {
    }

    public final String a(Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        try {
            PackageManager packageManager = a3.f181960a.getPackageManager();
            ActivityInfo activityInfo = packageManager != null ? packageManager.getActivityInfo(new ComponentName(a3.f181960a, (Class<?>) clazz), 128) : null;
            if (activityInfo != null) {
                String str = activityInfo.processName;
                if (str != null) {
                    return str;
                }
            }
            return "";
        } catch (PackageManager.NameNotFoundException e16) {
            m2.e("Luggage.LuggageMiniProgramProcess", "processNameOfComponent: catch cmpClass[" + clazz + "] " + e16.getMessage(), null);
            return null;
        }
    }
}
