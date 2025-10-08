package n5;

import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public abstract class s1 {
    public static void a(ViewGroup viewGroup, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!t1.f308859b) {
            try {
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("suppressLayout", Boolean.TYPE);
                t1.f308858a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            t1.f308859b = true;
        }
        Method method = t1.f308858a;
        if (method != null) {
            try {
                method.invoke(viewGroup, Boolean.valueOf(z16));
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
    }
}
