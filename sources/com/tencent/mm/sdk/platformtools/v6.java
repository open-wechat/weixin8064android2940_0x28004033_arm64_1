package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class v6 {

    /* renamed from: a, reason: collision with root package name */
    public static final f5 f182556a = new f5("rt_vrfy_mt", TimeUnit.HOURS.toMillis(24), true, true);

    /* renamed from: b, reason: collision with root package name */
    public static final Set f182557b = new HashSet(Arrays.asList("matrix-artmisc", "matrix-hookcommon"));

    public static File a(Context context) {
        File dir = context.getDir("rt_vrfy_mt", 0);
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
}
