package com.tencent.mm.sdk.platformtools;

import android.app.Application;
import java.lang.reflect.Method;

/* loaded from: classes9.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static Application f182130a;

    /* renamed from: b, reason: collision with root package name */
    public static Application f182131b;

    public static synchronized Application a() {
        Application application = f182130a;
        if (application != null) {
            return application;
        }
        Application application2 = f182131b;
        if (application2 != null) {
            return application2;
        }
        Application applicationB = b();
        f182131b = applicationB;
        if (applicationB != null) {
            return applicationB;
        }
        throw new IllegalStateException("Please make sure you do not call Applications#context() before or inside Application#attachBaseContext(Context). If you have to, please call Applications#attach(Application) first.");
    }

    public static Application b() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("android.app.AppGlobals").getDeclaredMethod("getInitialApplication", new Class[0]);
            declaredMethod.setAccessible(true);
            return (Application) declaredMethod.invoke(null, new Object[0]);
        } catch (Exception e16) {
            try {
                Method declaredMethod2 = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]);
                declaredMethod2.setAccessible(true);
                return (Application) declaredMethod2.invoke(null, new Object[0]);
            } catch (Exception e17) {
                m2.s("MicroMsg.sdk.ApplicationGlobal", "get activity thread fail, error = " + e16.getMessage() + " & " + e17.getMessage(), null);
                return null;
            }
        }
    }
}
