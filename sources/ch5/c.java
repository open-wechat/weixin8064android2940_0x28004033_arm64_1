package ch5;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class c {
    public static Object a(Object obj, String str) throws NoSuchFieldException, SecurityException {
        Class<?> superclass = obj.getClass();
        while (superclass != null && superclass != Object.class) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
            } catch (Exception e16) {
                b.a("enricwu", "[getFieldInternal] throw Exception : " + e16.getMessage());
            }
        }
        return null;
    }

    public static Object b(Object obj, String str, Class[] clsArr, Object... objArr) throws NoSuchMethodException, SecurityException {
        if (obj == null) {
            throw new IllegalArgumentException("Target object cannot be null for instance method invocation.");
        }
        Class<?> cls = obj.getClass();
        Class<?> superclass = cls;
        while (superclass != null && superclass != Object.class) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod.invoke(obj, objArr);
            } catch (NoSuchMethodException unused) {
                superclass = superclass.getSuperclass();
            } catch (Exception e16) {
                b.a("enricwu", "[invokeInternal] throw Exception : " + e16.getMessage());
            }
        }
        return null;
    }

    public static Object c(Object obj, String str) throws SecurityException {
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = obj instanceof Class ? (Class) obj : obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            Collections.addAll(arrayList, superclass.getDeclaredFields());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Field field = (Field) it.next();
            if (TextUtils.equals(field.getType().getSimpleName(), str)) {
                field.setAccessible(true);
                return field.get(obj);
            }
        }
        return null;
    }
}
