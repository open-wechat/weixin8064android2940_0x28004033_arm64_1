package com.tencent.mm.sdcard_migrate;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes11.dex */
public class a implements c {
    public final void a(int i16, String str, Throwable th6, String str2, Object... objArr) {
        String str3;
        String str4 = "[@" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ENGLISH).format(new Date()) + "|" + g.f181863a + "]";
        if (objArr == null || objArr.length == 0) {
            str3 = str4 + str2;
        } else {
            str3 = str4 + String.format(str2, objArr);
        }
        if (th6 != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th6.printStackTrace(printWriter);
            printWriter.flush();
            str3 = str3 + "\n" + stringWriter.toString();
            printWriter.close();
        }
        boolean[] zArr = g.f181865c;
        synchronized (zArr) {
            if (zArr[0]) {
                g.a(i16, str, str3);
            } else if (i16 != 3) {
                ExtStorageMigrateMonitor$PendingOps extStorageMigrateMonitor$PendingOps = g.f181866d;
                extStorageMigrateMonitor$PendingOps.getClass();
                extStorageMigrateMonitor$PendingOps.f181856e.add(new f(i16, str, str3));
            }
        }
    }
}
