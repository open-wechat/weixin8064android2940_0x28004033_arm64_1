package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class hp {

    /* renamed from: com.tencent.mapsdk.internal.hp$1 */
    /* loaded from: classes6.dex */
    public static class AnonymousClass1 implements InvocationHandler {

        /* renamed from: a */
        final /* synthetic */ Object f31267a = null;

        /* renamed from: b */
        final /* synthetic */ Class f31268b;

        /* renamed from: c */
        final /* synthetic */ String f31269c;

        public AnonymousClass1(Class cls, String str) {
            cls = cls;
            str = str;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws SecurityException {
            if (this.f31267a != null) {
                method.setAccessible(true);
                return method.invoke(this.f31267a, objArr);
            }
            if (cls == method.getReturnType() || method.getReturnType().isAssignableFrom(cls) || cls.isAssignableFrom(method.getReturnType())) {
                return obj;
            }
            System.out.println(str + "\uff1acall method[" + method.getName() + "(...)->" + method.getReturnType() + "]");
            return a.a(method.getReturnType());
        }
    }

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        static final Map<Class<?>, Object> f31270a;

        static {
            HashMap map = new HashMap();
            f31270a = map;
            Class cls = Boolean.TYPE;
            Boolean bool = Boolean.FALSE;
            map.put(cls, bool);
            map.put(Boolean.class, bool);
            map.put(Byte.TYPE, (byte) 0);
            map.put(Byte.class, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Short.class, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Integer.class, 0);
            map.put(Long.TYPE, 0L);
            map.put(Long.class, 0L);
            map.put(Character.TYPE, (char) 0);
            map.put(Character.class, (char) 0);
            Class cls2 = Float.TYPE;
            Float fValueOf = Float.valueOf(0.0f);
            map.put(cls2, fValueOf);
            map.put(Float.class, fValueOf);
            Class cls3 = Double.TYPE;
            Double dValueOf = Double.valueOf(0.0d);
            map.put(cls3, dValueOf);
            map.put(Double.class, dValueOf);
            map.put(String.class, "");
        }

        public static <T> T a(Class<T> cls) {
            return (T) f31270a.get(cls);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> T a(java.lang.Class<T> r10, java.lang.Object... r11) throws java.lang.SecurityException {
        /*
            r0 = 0
            if (r10 == 0) goto L9a
            boolean r1 = r10.isEnum()
            if (r1 != 0) goto L9a
            boolean r1 = r10.isInterface()
            if (r1 != 0) goto L9a
            boolean r1 = r10.isAnnotation()
            if (r1 != 0) goto L9a
            boolean r1 = r10.isArray()
            if (r1 == 0) goto L1d
            goto L9a
        L1d:
            java.lang.reflect.Constructor[] r1 = r10.getDeclaredConstructors()
            r2 = 0
            r3 = r2
        L23:
            int r4 = r1.length
            if (r3 >= r4) goto L84
            r4 = r1[r3]
            java.lang.Class[] r4 = r4.getParameterTypes()
            int r5 = r4.length
            int r6 = r11.length
            r7 = 1
            if (r5 != r6) goto L58
            r5 = r2
            r6 = r5
        L33:
            int r8 = r4.length
            if (r5 >= r8) goto L53
            r8 = r4[r5]
            r9 = r11[r5]
            java.lang.Class r9 = r9.getClass()
            if (r8 == r9) goto L4e
            r8 = r4[r5]
            r9 = r11[r5]
            java.lang.Class r9 = r9.getClass()
            boolean r8 = r8.isAssignableFrom(r9)
            if (r8 == 0) goto L50
        L4e:
            int r6 = r6 + 1
        L50:
            int r5 = r5 + 1
            goto L33
        L53:
            int r4 = r4.length
            if (r6 != r4) goto L58
            r4 = r7
            goto L59
        L58:
            r4 = r2
        L59:
            if (r4 == 0) goto L81
            r4 = r1[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L67 java.lang.InstantiationException -> L70 java.lang.IllegalAccessException -> L79
            r4.setAccessible(r7)     // Catch: java.lang.reflect.InvocationTargetException -> L67 java.lang.InstantiationException -> L70 java.lang.IllegalAccessException -> L79
            r4 = r1[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L67 java.lang.InstantiationException -> L70 java.lang.IllegalAccessException -> L79
            java.lang.Object r10 = r4.newInstance(r11)     // Catch: java.lang.reflect.InvocationTargetException -> L67 java.lang.InstantiationException -> L70 java.lang.IllegalAccessException -> L79
            return r10
        L67:
            r4 = move-exception
            java.lang.String r5 = r4.getMessage()
            com.tencent.mapsdk.core.utils.log.LogUtil.c(r5, r4)
            goto L81
        L70:
            r4 = move-exception
            java.lang.String r5 = r4.getMessage()
            com.tencent.mapsdk.core.utils.log.LogUtil.c(r5, r4)
            goto L81
        L79:
            r4 = move-exception
            java.lang.String r5 = r4.getMessage()
            com.tencent.mapsdk.core.utils.log.LogUtil.c(r5, r4)
        L81:
            int r3 = r3 + 1
            goto L23
        L84:
            java.lang.Object r10 = r10.newInstance()     // Catch: java.lang.InstantiationException -> L89 java.lang.IllegalAccessException -> L92
            return r10
        L89:
            r10 = move-exception
            java.lang.String r11 = r10.getMessage()
            com.tencent.mapsdk.core.utils.log.LogUtil.c(r11, r10)
            goto L9a
        L92:
            r10 = move-exception
            java.lang.String r11 = r10.getMessage()
            com.tencent.mapsdk.core.utils.log.LogUtil.c(r11, r10)
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.hp.a(java.lang.Class, java.lang.Object[]):java.lang.Object");
    }

    private static <C> C b(Class<C> cls, String str) {
        return (C) a((Class) cls, str);
    }

    private static <C> C a(Class<C> cls) {
        return (C) a((Class) cls, "\u63a5\u53e3[" + cls + "]\u672a\u5b9e\u73b0\uff0c\u8c03\u7528\u65b9\u6cd5\u90fd\u8fd4\u56de\u9ed8\u8ba4\u503c");
    }

    public static <C> C a(Class<C> cls, String str) {
        if (cls.isInterface()) {
            return (C) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.tencent.mapsdk.internal.hp.1

                /* renamed from: a */
                final /* synthetic */ Object f31267a = null;

                /* renamed from: b */
                final /* synthetic */ Class f31268b;

                /* renamed from: c */
                final /* synthetic */ String f31269c;

                public AnonymousClass1(Class cls2, String str2) {
                    cls = cls2;
                    str = str2;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) throws SecurityException {
                    if (this.f31267a != null) {
                        method.setAccessible(true);
                        return method.invoke(this.f31267a, objArr);
                    }
                    if (cls == method.getReturnType() || method.getReturnType().isAssignableFrom(cls) || cls.isAssignableFrom(method.getReturnType())) {
                        return obj;
                    }
                    System.out.println(str + "\uff1acall method[" + method.getName() + "(...)->" + method.getReturnType() + "]");
                    return a.a(method.getReturnType());
                }
            });
        }
        return null;
    }

    private static boolean a(Class<?>[] clsArr, Object[] objArr) {
        if (clsArr.length != objArr.length) {
            return false;
        }
        int i16 = 0;
        for (int i17 = 0; i17 < clsArr.length; i17++) {
            if (clsArr[i17] == objArr[i17].getClass() || clsArr[i17].isAssignableFrom(objArr[i17].getClass())) {
                i16++;
            }
        }
        return i16 == clsArr.length;
    }

    private static void a(Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (obj == null) {
            return;
        }
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (IllegalAccessException e16) {
            LogUtil.c(e16.getMessage(), e16);
        } catch (NoSuchFieldException e17) {
            LogUtil.c(e17.getMessage(), e17);
        }
    }

    public static Object a(Object obj, String str) throws NoSuchFieldException, SecurityException {
        if (obj == null) {
            return null;
        }
        Class<?> cls = obj.getClass();
        if (obj instanceof Class) {
            cls = (Class) obj;
        }
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            if (Modifier.isStatic(declaredField.getModifiers())) {
                return declaredField.get(cls);
            }
            return declaredField.get(obj);
        } catch (IllegalAccessException e16) {
            LogUtil.c(e16.getMessage(), e16);
            return null;
        } catch (NoSuchFieldException e17) {
            LogUtil.c(e17.getMessage(), e17);
            return null;
        }
    }

    private static Object a(Object obj, String str, Object... objArr) throws SecurityException {
        if (obj == null) {
            return null;
        }
        int length = objArr.length;
        Class[] clsArr = new Class[length];
        for (int i16 = 0; i16 < length; i16++) {
            clsArr[i16] = objArr[i16].getClass();
        }
        try {
            Method methodA = a((Class) obj.getClass(), str, clsArr);
            if (methodA != null) {
                methodA.setAccessible(true);
                return methodA.invoke(obj, objArr);
            }
        } catch (IllegalAccessException e16) {
            LogUtil.c(e16.getMessage(), e16);
        } catch (InvocationTargetException e17) {
            LogUtil.c(e17.getMessage(), e17);
        }
        return null;
    }

    private static Object a(Object obj, String str, Class[] clsArr, Object[] objArr) throws SecurityException {
        if (obj == null) {
            return null;
        }
        try {
            Method methodA = a((Class) obj.getClass(), str, clsArr);
            if (methodA != null) {
                methodA.setAccessible(true);
                return methodA.invoke(obj, objArr);
            }
        } catch (IllegalAccessException e16) {
            LogUtil.c(e16.getMessage(), e16);
        } catch (InvocationTargetException e17) {
            LogUtil.c(e17.getMessage(), e17);
        }
        return null;
    }

    private static Method a(Class cls, String str, Class[] clsArr) {
        try {
            return cls.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e16) {
            if (cls.getSuperclass() != Object.class) {
                return a(cls.getSuperclass(), str, clsArr);
            }
            LogUtil.c(e16.getMessage(), e16);
            return null;
        }
    }

    public static Class a(String str, ClassLoader classLoader) {
        try {
            return Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException e16) {
            LogUtil.c(e16.getMessage(), e16);
            return null;
        }
    }

    public static <T> Class<? extends T> a(String str, Class<T> cls, ClassLoader classLoader) {
        try {
            Class<? extends T> cls2 = (Class<? extends T>) Class.forName(str, false, classLoader);
            if (cls.isAssignableFrom(cls2)) {
                return cls2;
            }
            return null;
        } catch (ClassNotFoundException e16) {
            LogUtil.c(e16.getMessage(), e16);
            return null;
        }
    }
}
