package com.tencent.thumbplayer.utils;

import java.lang.reflect.Method;

/* loaded from: classes10.dex */
public class TPPrimaryReflectUtil {
    public static final String TAG = "TPPrimaryReflectUtil";
    private static Method sForNameMethod;
    private static Method sGetDeclaredMethod;
    private static Method sGetFieldMethod;

    static {
        try {
            sForNameMethod = Class.class.getDeclaredMethod("forName", String.class);
            sGetDeclaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            sGetFieldMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6.getMessage());
        }
    }

    private static boolean canReflection() {
        return (sForNameMethod == null || sGetDeclaredMethod == null || sGetFieldMethod == null) ? false : true;
    }

    private static Method getMethod(String str, String str2, Class[] clsArr) {
        Method method;
        Method method2 = null;
        if (!canReflection()) {
            return null;
        }
        try {
            method = (Method) sGetDeclaredMethod.invoke((Class) sForNameMethod.invoke(null, str), str2, clsArr);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            method.setAccessible(true);
            return method;
        } catch (Throwable th7) {
            th = th7;
            method2 = method;
            TPLogUtil.e(TAG, th.getMessage());
            return method2;
        }
    }

    public static Object invokeMethod(Object obj, String str, String str2, Class[] clsArr, Object... objArr) {
        try {
            Method method = getMethod(str, str2, clsArr);
            if (method != null) {
                return method.invoke(obj, objArr);
            }
            return null;
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, th6.getMessage());
            return null;
        }
    }
}
