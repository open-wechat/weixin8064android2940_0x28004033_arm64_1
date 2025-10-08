package vi;

import android.app.Application;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static Application f381890a;

    public static Application a() throws NoSuchMethodException, SecurityException {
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
                j.f("Matrix.ApplicationGlobal", "get activity thread fail, error = " + e16.getMessage() + " & " + e17.getMessage(), new Object[0]);
                return null;
            }
        }
    }
}
