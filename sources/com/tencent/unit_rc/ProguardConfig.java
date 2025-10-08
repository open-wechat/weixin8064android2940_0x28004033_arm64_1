package com.tencent.unit_rc;

import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wk5.i0;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0087 J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J$\u0010\f\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0007J&\u0010\r\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0003R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/unit_rc/ProguardConfig;", "", "", "className", "Ljava/lang/Class;", "clazz", "Loh5/f0;", "register", "registerClass", "findClass", "methodName", "signature", "findMethod", "findMethodInternal", "", "classMap", "Ljava/util/Map;", "<init>", "()V", "unit_rc_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes11.dex */
public final class ProguardConfig {
    public static final ProguardConfig INSTANCE = new ProguardConfig();
    private static final Map<String, String> classMap = new LinkedHashMap();

    private ProguardConfig() {
    }

    public static final synchronized String findClass(String className) {
        String str;
        o.g(className, "className");
        UnitRCLog.info("findClass ".concat(className));
        str = classMap.get(className);
        UnitRCLog.info("foundClass " + className + ' ' + str);
        if (str == null) {
            throw new IllegalStateException("Class " + className + " not found");
        }
        return str;
    }

    public static final String findMethod(Class<?> clazz, String methodName, String signature) throws SecurityException {
        o.g(clazz, "clazz");
        o.g(methodName, "methodName");
        o.g(signature, "signature");
        UnitRCLog.info("findMethod " + clazz + ' ' + methodName + ' ' + signature);
        String strFindMethodInternal = findMethodInternal(clazz, methodName, signature);
        if (strFindMethodInternal != null) {
            UnitRCLog.info("foundMethod " + strFindMethodInternal + ", " + methodName + " in " + clazz);
            return strFindMethodInternal;
        }
        Class<?>[] interfaces = clazz.getInterfaces();
        o.f(interfaces, "clazz.interfaces");
        for (Class<?> inf : interfaces) {
            o.f(inf, "inf");
            String strFindMethodInternal2 = findMethodInternal(inf, methodName, signature);
            if (strFindMethodInternal2 != null) {
                UnitRCLog.info("foundMethod " + strFindMethodInternal2 + ", " + methodName + " in " + inf);
                return strFindMethodInternal2;
            }
        }
        throw new IllegalStateException("Method " + methodName + " not found");
    }

    private static final String findMethodInternal(Class<?> clazz, String methodName, String signature) throws SecurityException {
        Method method;
        boolean zB;
        Method[] declaredMethods = clazz.getDeclaredMethods();
        o.f(declaredMethods, "clazz.declaredMethods");
        int length = declaredMethods.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                method = null;
                break;
            }
            method = declaredMethods[i16];
            URMethodAnnotation uRMethodAnnotation = (URMethodAnnotation) method.getAnnotation(URMethodAnnotation.class);
            if (uRMethodAnnotation != null) {
                String strName = uRMethodAnnotation.name();
                zB = o.b(uRMethodAnnotation.signature(), signature) & o.b(strName, methodName);
            } else {
                zB = false;
            }
            if (zB) {
                break;
            }
            i16++;
        }
        if (method != null) {
            return method.getName();
        }
        return null;
    }

    public static final synchronized void register(String className, Class<?> clazz) {
        o.g(className, "className");
        o.g(clazz, "clazz");
        StringBuilder sb6 = new StringBuilder();
        Package r36 = clazz.getPackage();
        String name = r36 != null ? r36.getName() : null;
        if (name == null) {
            name = "";
        }
        sb6.append(name);
        sb6.append('.');
        sb6.append(clazz.getSimpleName());
        String strT = i0.t(sb6.toString(), ".", "/", false, 4, null);
        UnitRCLog.info("register " + className + ", " + strT);
        classMap.put(className, strT);
        registerClass(strT, clazz);
    }

    public static final native void registerClass(String str, Class<?> cls);
}
