package com.tencent.mm.plugin.appbrand.app;

import android.app.Application;
import android.os.Handler;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public abstract class b {
    public static void a(Application application) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
        method.setAccessible(true);
        Object objInvoke = method.invoke(null, new Object[0]);
        if (objInvoke == null) {
            Field field = application.getClass().getField("mLoadedApk");
            field.setAccessible(true);
            Object obj = field.get(application);
            Field declaredField = obj.getClass().getDeclaredField("mActivityThread");
            declaredField.setAccessible(true);
            objInvoke = declaredField.get(obj);
        }
        a.f70654a = objInvoke;
        Field declaredField2 = objInvoke.getClass().getDeclaredField("mH");
        declaredField2.setAccessible(true);
        a.f70655b = (Handler) declaredField2.get(objInvoke);
    }
}
