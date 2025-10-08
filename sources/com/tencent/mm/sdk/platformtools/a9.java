package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class a9 {

    /* renamed from: a, reason: collision with root package name */
    public static final f5 f181977a = new f5("wv_rss_rpt", TimeUnit.HOURS.toMillis(24), true, true);

    public static File a(Context context) {
        File dir = context.getDir("wv_reserved_space_shinker", 0);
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

    public static void c(Context context) {
        try {
            if (!z.f182626k) {
                String strB = b(context, "enabled");
                if (TextUtils.isEmpty(strB)) {
                    com.tencent.mm.app.b5.c("MicroMsg.WVReservedSpaceShinkerWrapper", "[-] Fail to get marker file name, skip marking disabled.", new Object[0]);
                    return;
                }
                File file = new File(a(context), strB);
                if (file.exists() && !file.delete()) {
                    com.tencent.mm.app.b5.c("MicroMsg.WVReservedSpaceShinkerWrapper", "[-] Fail to mark disabled.", new Object[0]);
                    return;
                }
                com.tencent.mm.app.b5.e("MicroMsg.WVReservedSpaceShinkerWrapper", "[+] Mark disabled successfully.", new Object[0]);
            }
        } catch (Throwable th6) {
            com.tencent.mm.app.b5.d("MicroMsg.WVReservedSpaceShinkerWrapper", th6, "[-] Fail to mark disabled.", new Object[0]);
        }
    }
}
