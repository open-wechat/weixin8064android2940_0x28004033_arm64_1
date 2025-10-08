package du4;

import android.content.Context;
import android.content.pm.PackageManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class h extends c {
    @Override // du4.p
    public String a() {
        return "package";
    }

    @Override // du4.p
    public String c() {
        return "android.content.pm.IPackageManager";
    }

    @Override // du4.c, du4.p
    public void d(Object serviceBinderProxy) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls;
        kotlin.jvm.internal.o.g(serviceBinderProxy, "serviceBinderProxy");
        PackageManager packageManager = a3.f181960a.getPackageManager();
        if (packageManager != null) {
            try {
                Field declaredField = packageManager.getClass().getDeclaredField("mPM");
                m2.j("HookPackageManagerProcessor", "applicationPkgManager-mPM = " + declaredField, null);
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    declaredField.set(packageManager, serviceBinderProxy);
                }
            } catch (Throwable th6) {
                m2.j("HookPackageManagerProcessor", String.valueOf(th6.getMessage()), null);
                if (a3.q()) {
                    Field[] declaredFields = packageManager.getClass().getDeclaredFields();
                    kotlin.jvm.internal.o.f(declaredFields, "getDeclaredFields(...)");
                    e(packageManager, declaredFields, serviceBinderProxy);
                }
            }
        }
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                Field declaredField2 = cls.getDeclaredField("sPackageManager");
                m2.j("HookPackageManagerProcessor", "activityThread-sPackageManager = " + declaredField2, null);
                if (declaredField2 != null) {
                    declaredField2.setAccessible(true);
                    declaredField2.set(cls, serviceBinderProxy);
                }
            } catch (Throwable th7) {
                m2.j("HookPackageManagerProcessor", String.valueOf(th7.getMessage()), null);
                if (a3.q()) {
                    Context context = a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                    method.setAccessible(true);
                    Object objInvoke = method.invoke(null, new Object[0]);
                    if (objInvoke == null) {
                        Field field = context.getClass().getField("mLoadedApk");
                        field.setAccessible(true);
                        Object obj = field.get(context);
                        Field declaredField3 = obj.getClass().getDeclaredField("mActivityThread");
                        declaredField3.setAccessible(true);
                        objInvoke = declaredField3.get(obj);
                    }
                    Field[] declaredFields2 = cls.getDeclaredFields();
                    kotlin.jvm.internal.o.f(declaredFields2, "getDeclaredFields(...)");
                    e(objInvoke, declaredFields2, serviceBinderProxy);
                }
            }
        }
    }

    public final void e(Object obj, Field[] fieldArr, Object obj2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        ArrayList arrayList;
        Class<?>[] interfaces;
        Field field = null;
        if (!(!(fieldArr.length == 0))) {
            fieldArr = null;
        }
        if (fieldArr != null) {
            int length = fieldArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                Field field2 = fieldArr[i16];
                Object obj3 = obj != null ? field2.get(obj) : null;
                if (obj3 == null || (interfaces = obj3.getClass().getInterfaces()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(interfaces.length);
                    for (Class<?> cls : interfaces) {
                        arrayList.add(cls.getSimpleName());
                    }
                }
                if (!(arrayList == null || arrayList.isEmpty()) && arrayList.contains("IPackageManager")) {
                    m2.j("HookPackageManagerProcessor", "found IPackageManager in " + obj, null);
                    field = field2;
                    break;
                }
                i16++;
            }
        }
        if (obj == null || field == null) {
            return;
        }
        field.setAccessible(true);
        field.set(obj, obj2);
    }
}
