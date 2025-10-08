package com.tencent.mm.app;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public abstract class p3 {
    public static void a(String str, String str2) {
        while (str2.length() > 8192) {
            try {
                int iLastIndexOf = str2.substring(0, 8192).lastIndexOf("\n");
                if (-1 == iLastIndexOf) {
                    com.tencent.mm.sdk.platformtools.m2.e(str, str2.substring(0, 8192), null);
                    str2 = str2.substring(8193);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e(str, str2.substring(0, iLastIndexOf), null);
                    str2 = str2.substring(iLastIndexOf + 1);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n(str, e16, "Failed printing stack trace.", new Object[0]);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e(str, str2, null);
        com.tencent.mm.sdk.platformtools.m2.b();
    }

    public static Object b(Callable callable) {
        try {
            return callable.call();
        } catch (Throwable unused) {
            return null;
        }
    }
}
