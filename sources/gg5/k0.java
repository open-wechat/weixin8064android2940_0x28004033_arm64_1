package gg5;

import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public abstract class k0 {
    public static Object a(String str, String str2) {
        try {
            return Class.forName(str).getField(str2).get(null);
        } catch (Throwable th6) {
            w3.d("ReflectionUtils", "getFieldStatic, error", th6);
            return null;
        }
    }

    public static Object b(Object obj, String str) {
        return c(obj, str, null, new Object[0]);
    }

    public static Object c(Object obj, String str, Class[] clsArr, Object... objArr) {
        if (obj == null) {
            return null;
        }
        try {
            Method method = obj.getClass().getMethod(str, clsArr);
            method.setAccessible(true);
            if (objArr.length == 0) {
                objArr = null;
            }
            return method.invoke(obj, objArr);
        } catch (Throwable th6) {
            w3.d("ReflectionUtils", "invokeInstance, error", th6);
            return null;
        }
    }

    public static Object d(String str, String str2) {
        try {
            return Class.forName(str).getMethod(str2, new Class[0]).invoke(null, new Object[0]);
        } catch (Throwable th6) {
            w3.d("ReflectionUtils", "invokeStatic, error", th6);
            return null;
        }
    }
}
