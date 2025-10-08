package com.tencent.midas.comm.log.internal;

import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.Locale;

/* loaded from: classes6.dex */
public class APCallbackLogger {
    private static Object logCallbackObj;
    private static Method onLoggingMethod;

    public static boolean init(String str) throws ClassNotFoundException {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            Class<?> cls = Class.forName(str);
            logCallbackObj = cls.newInstance();
            onLoggingMethod = cls.getDeclaredMethod("onLogging", Integer.TYPE, String.class, String.class);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void log(int i16, String str, String str2) {
        Method method;
        int i17 = 0;
        while (i17 < str2.length()) {
            try {
                int i18 = i17 + 3600;
                String strSubstring = str2.length() <= i18 ? str2.substring(i17) : str2.substring(i17, i18);
                Object obj = logCallbackObj;
                if (obj != null && (method = onLoggingMethod) != null) {
                    try {
                        method.invoke(obj, Integer.valueOf(i16), str, strSubstring);
                    } catch (Exception unused) {
                    }
                }
                i17 = i18;
            } catch (Throwable th6) {
                String.format(Locale.CHINA, "print log error: <%s>%s", th6.getClass().getName(), th6.getMessage());
                return;
            }
        }
    }

    public static void release() {
        logCallbackObj = null;
        onLoggingMethod = null;
    }
}
