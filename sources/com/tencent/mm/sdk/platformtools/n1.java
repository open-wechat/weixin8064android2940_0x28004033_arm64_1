package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class n1 {

    /* renamed from: a, reason: collision with root package name */
    public static final f5 f182350a = new f5("gc_sst_w", TimeUnit.HOURS.toMillis(24), true, true);

    public static File a(Context context) {
        File dir = context.getDir("gc_ss_trim", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    public static String b(Context context, String str) {
        String strV = com.tencent.mm.app.z.f51272c;
        if (TextUtils.isEmpty(strV)) {
            strV = x8.V(context, Process.myPid());
        }
        if (TextUtils.isEmpty(strV)) {
            return null;
        }
        return strV.replace('.', '_').replace(":", "__") + "_" + str;
    }

    public static boolean c(Context context) {
        return !z.f182626k && Build.VERSION.SDK_INT < 26;
    }
}
