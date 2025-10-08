package com.tencent.midas.comm;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: classes4.dex */
public class APBeanUtil {
    public static void copyProperties(Object obj, Object obj2) {
        try {
            copyPropertiesExclude(obj, obj2, null, true);
        } catch (Exception unused) {
        }
    }

    public static void copyPropertiesExclude(Object obj, Object obj2, String[] strArr, boolean z16) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method[] declaredMethods;
        Method[] declaredMethods2;
        Object objInvoke;
        List listAsList = (strArr == null || strArr.length <= 0) ? null : Arrays.asList(strArr);
        if (z16) {
            declaredMethods = obj.getClass().getMethods();
            declaredMethods2 = obj2.getClass().getMethods();
        } else {
            declaredMethods = obj.getClass().getDeclaredMethods();
            declaredMethods2 = obj2.getClass().getDeclaredMethods();
        }
        for (Method method : declaredMethods) {
            String name = method.getName();
            if (name.contains("get") && (listAsList == null || !listAsList.contains(name.substring(3).toLowerCase()))) {
                Method methodFindMethodByName = findMethodByName(declaredMethods2, "set" + name.substring(3));
                if (methodFindMethodByName != null && (objInvoke = method.invoke(obj, new Object[0])) != null && (!(objInvoke instanceof Collection) || ((Collection) objInvoke).size() > 0)) {
                    methodFindMethodByName.invoke(obj2, objInvoke);
                }
            }
        }
    }

    public static void copyPropertiesInclude(Object obj, Object obj2, String[] strArr, boolean z16) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method[] declaredMethods;
        Method[] declaredMethods2;
        Object objInvoke;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        List listAsList = Arrays.asList(strArr);
        if (z16) {
            declaredMethods = obj.getClass().getMethods();
            declaredMethods2 = obj2.getClass().getMethods();
        } else {
            declaredMethods = obj.getClass().getDeclaredMethods();
            declaredMethods2 = obj2.getClass().getDeclaredMethods();
        }
        for (Method method : declaredMethods) {
            String name = method.getName();
            if (name.contains("get")) {
                String strSubstring = name.substring(3);
                if (listAsList.contains(strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1))) {
                    Method methodFindMethodByName = findMethodByName(declaredMethods2, "set" + name.substring(3));
                    if (methodFindMethodByName != null && (objInvoke = method.invoke(obj, new Object[0])) != null && (!(objInvoke instanceof Collection) || ((Collection) objInvoke).size() > 0)) {
                        methodFindMethodByName.invoke(obj2, objInvoke);
                    }
                }
            }
        }
    }

    public static Method findMethodByName(Method[] methodArr, String str) {
        for (int i16 = 0; i16 < methodArr.length; i16++) {
            if (methodArr[i16].getName().equals(str)) {
                return methodArr[i16];
            }
        }
        return null;
    }
}
