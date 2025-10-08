package h55;

import android.text.Spannable;
import android.text.method.MetaKeyKeyListener;
import android.view.View;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public abstract class c {
    public static void a(Spannable spannable) {
        Class<?> superclass;
        Class<?>[] clsArr = {Spannable.class};
        try {
            superclass = Class.forName(MetaKeyKeyListener.class.getName());
        } catch (Throwable unused) {
            superclass = null;
        }
        Method declaredMethod = null;
        while (superclass != Object.class) {
            try {
                declaredMethod = superclass.getDeclaredMethod("resetLockedMeta", clsArr);
            } catch (Throwable unused2) {
            }
            superclass = superclass.getSuperclass();
        }
        Object[] objArr = {spannable};
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (Throwable unused3) {
        }
    }

    public static void b(View view, Spannable spannable) {
        Class<?> superclass;
        Class<?>[] clsArr = {Spannable.class};
        try {
            superclass = Class.forName(MetaKeyKeyListener.class.getName());
        } catch (Throwable unused) {
            superclass = null;
        }
        Method declaredMethod = null;
        while (superclass != Object.class) {
            try {
                declaredMethod = superclass.getDeclaredMethod("stopSelecting", clsArr);
            } catch (Throwable unused2) {
            }
            superclass = superclass.getSuperclass();
        }
        Object[] objArr = {view, spannable};
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (Throwable unused3) {
        }
    }
}
