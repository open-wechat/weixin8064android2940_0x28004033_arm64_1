package hn5;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class b {

    /* renamed from: a */
    public final Class f263457a;

    /* renamed from: b */
    public final Object f263458b;

    public b(Class cls, Object obj) {
        this.f263457a = cls;
        this.f263458b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AccessibleObject a(AccessibleObject accessibleObject) throws SecurityException {
        if (accessibleObject == 0) {
            return null;
        }
        if (accessibleObject instanceof Member) {
            Member member = (Member) accessibleObject;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return accessibleObject;
            }
        }
        if (!accessibleObject.isAccessible()) {
            accessibleObject.setAccessible(true);
        }
        return accessibleObject;
    }

    public static b h(Object obj) {
        return new b(obj == null ? Object.class : obj.getClass(), obj);
    }

    public static b i(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(str);
            return new b(cls, cls);
        } catch (Exception e16) {
            throw new c(e16);
        }
    }

    public static b j(Method method, Object obj, Object... objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            a(method);
            if (method.getReturnType() != Void.TYPE) {
                return h(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return h(obj);
        } catch (Exception e16) {
            throw new c(e16);
        }
    }

    public static Class[] m(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class[] clsArr = new Class[objArr.length];
        for (int i16 = 0; i16 < objArr.length; i16++) {
            Object obj = objArr[i16];
            clsArr[i16] = obj == null ? a.class : obj.getClass();
        }
        return clsArr;
    }

    public static Class n(Class cls) {
        if (cls == null) {
            return null;
        }
        return cls.isPrimitive() ? Boolean.TYPE == cls ? Boolean.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : Byte.TYPE == cls ? Byte.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Character.TYPE == cls ? Character.class : Void.TYPE == cls ? Void.class : cls : cls;
    }

    public b b(String str, Object... objArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        Object obj = this.f263458b;
        Class<?>[] clsArrM = m(objArr);
        try {
            try {
                Class superclass = this.f263457a;
                try {
                    declaredMethod = superclass.getMethod(str, clsArrM);
                } catch (NoSuchMethodException unused) {
                    do {
                        try {
                            declaredMethod = superclass.getDeclaredMethod(str, clsArrM);
                        } catch (NoSuchMethodException unused2) {
                            superclass = superclass.getSuperclass();
                        }
                    } while (superclass != null);
                    throw new NoSuchMethodException();
                }
                return j(declaredMethod, obj, objArr);
            } catch (NoSuchMethodException unused3) {
                return j(l(str, clsArrM), obj, objArr);
            }
        } catch (NoSuchMethodException e16) {
            throw new c(e16);
        }
    }

    public b c() {
        return d(new Object[0]);
    }

    public b d(Object... objArr) throws NoSuchMethodException, SecurityException {
        Class cls = this.f263457a;
        Class<?>[] clsArrM = m(objArr);
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(clsArrM);
            try {
                return new b(declaredConstructor.getDeclaringClass(), ((Constructor) a(declaredConstructor)).newInstance(objArr));
            } catch (Exception e16) {
                throw new c(e16);
            }
        } catch (NoSuchMethodException e17) {
            for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                if (g(constructor.getParameterTypes(), clsArrM)) {
                    try {
                        return new b(constructor.getDeclaringClass(), ((Constructor) a(constructor)).newInstance(objArr));
                    } catch (Exception e18) {
                        throw new c(e18);
                    }
                }
            }
            throw new c(e17);
        }
    }

    public final Field e(String str) {
        Class superclass = this.f263457a;
        try {
            return (Field) a(superclass.getField(str));
        } catch (NoSuchFieldException e16) {
            do {
                try {
                    return (Field) a(superclass.getDeclaredField(str));
                } catch (NoSuchFieldException unused) {
                    superclass = superclass.getSuperclass();
                    if (superclass == null) {
                        throw new c(e16);
                    }
                }
            } while (superclass == null);
            throw new c(e16);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f263458b.equals(((b) obj).f263458b);
    }

    public Object f(String str) {
        try {
            Field fieldE = e(str);
            fieldE.getType();
            return fieldE.get(this.f263458b);
        } catch (Exception e16) {
            throw new c(e16);
        }
    }

    public final boolean g(Class[] clsArr, Class[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i16 = 0; i16 < clsArr2.length; i16++) {
            if (clsArr2[i16] != a.class && !n(clsArr[i16]).isAssignableFrom(n(clsArr2[i16]))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.f263458b.hashCode();
    }

    public b k(String str, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field fieldE = e(str);
            if ((fieldE.getModifiers() & 16) == 16) {
                Field declaredField = Field.class.getDeclaredField("modifiers");
                declaredField.setAccessible(true);
                declaredField.setInt(fieldE, fieldE.getModifiers() & (-17));
            }
            Object obj2 = this.f263458b;
            if (obj instanceof b) {
                obj = ((b) obj).f263458b;
            }
            fieldE.set(obj2, obj);
            return this;
        } catch (Exception e16) {
            throw new c(e16);
        }
    }

    public final Method l(String str, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        Class cls = this.f263457a;
        Method[] methods = cls.getMethods();
        int length = methods.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                Class superclass = cls;
                do {
                    for (Method method : superclass.getDeclaredMethods()) {
                        if (method.getName().equals(str) && g(method.getParameterTypes(), clsArr)) {
                            return method;
                        }
                    }
                    superclass = superclass.getSuperclass();
                } while (superclass != null);
                throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + cls + ".");
            }
            Method method2 = methods[i16];
            if (method2.getName().equals(str) && g(method2.getParameterTypes(), clsArr)) {
                return method2;
            }
            i16++;
        }
    }

    public String toString() {
        return this.f263458b.toString();
    }
}
