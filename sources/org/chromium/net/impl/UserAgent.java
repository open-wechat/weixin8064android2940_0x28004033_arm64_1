package org.chromium.net.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class UserAgent {
    private static final int VERSION_CODE_UNINITIALIZED = 0;
    private static final Object sLock = new Object();
    private static int sVersionCode;

    private UserAgent() {
    }

    private static void appendCronetVersion(StringBuilder sb6) {
        sb6.append(" Cronet/");
        sb6.append(ImplVersion.getCronetVersion());
    }

    public static String from(Context context) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(context.getPackageName());
        sb6.append('/');
        sb6.append(versionFromContext(context));
        sb6.append(" (Linux; U; Android ");
        sb6.append(Build.VERSION.RELEASE);
        sb6.append("; ");
        sb6.append(Locale.getDefault().toString());
        String str = Build.MODEL;
        if (str.length() > 0) {
            sb6.append("; ");
            sb6.append(str);
        }
        String str2 = Build.ID;
        if (str2.length() > 0) {
            sb6.append("; Build/");
            sb6.append(str2);
        }
        sb6.append(";");
        appendCronetVersion(sb6);
        sb6.append(')');
        return sb6.toString();
    }

    public static String getQuicUserAgentIdFrom(Context context) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(context.getPackageName());
        appendCronetVersion(sb6);
        return sb6.toString();
    }

    private static int versionFromContext(Context context) {
        int i16;
        synchronized (sLock) {
            if (sVersionCode == 0) {
                try {
                    sVersionCode = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    throw new IllegalStateException("Cannot determine package version");
                }
            }
            i16 = sVersionCode;
        }
        return i16;
    }
}
