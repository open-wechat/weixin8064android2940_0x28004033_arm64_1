package com.tencent.mm.ui;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public static final e2 f195423a = new e2();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f195424b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f195425c = new LinkedHashMap();

    public final Object a(Class clazz) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Constructor constructor;
        kotlin.jvm.internal.o.g(clazz, "clazz");
        LinkedHashMap linkedHashMap = (LinkedHashMap) f195425c;
        Object objNewInstance = linkedHashMap.get(clazz);
        if (objNewInstance == null) {
            objNewInstance = null;
            try {
                String name = clazz.getName();
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) f195424b;
                Object obj = linkedHashMap2.get(name);
                Object obj2 = obj;
                if (obj == null) {
                    try {
                        Constructor declaredConstructor = clazz.getDeclaredConstructor(new Class[0]);
                        declaredConstructor.setAccessible(true);
                        constructor = declaredConstructor;
                    } catch (NoSuchMethodException unused) {
                        constructor = null;
                    }
                    linkedHashMap2.put(name, constructor);
                    obj2 = constructor;
                }
                Constructor constructor2 = (Constructor) obj2;
                if (constructor2 != null) {
                    objNewInstance = constructor2.newInstance(new Object[0]);
                }
            } catch (NoSuchMethodException unused2) {
            }
            linkedHashMap.put(clazz, objNewInstance);
        }
        return objNewInstance;
    }
}
