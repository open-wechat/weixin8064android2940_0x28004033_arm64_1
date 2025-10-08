package n5;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public abstract class w1 {

    /* renamed from: b */
    public static Field f308876b;

    /* renamed from: c */
    public static boolean f308877c;

    /* renamed from: a */
    public static final a2 f308875a = new z1();

    /* renamed from: d */
    public static final Property f308878d = new u1(Float.class, "translationAlpha");

    /* renamed from: e */
    public static final Property f308879e = new v1(Rect.class, "clipBounds");

    public static void a(View view, Matrix matrix) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!y1.f308897j) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("setAnimationMatrix", Matrix.class);
                y1.f308896i = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            y1.f308897j = true;
        }
        Method method = y1.f308896i;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException e16) {
                throw new RuntimeException(e16.getCause());
            } catch (InvocationTargetException unused2) {
            }
        }
    }

    public static void b(View view, int i16, int i17, int i18, int i19) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!z1.f308901l) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setLeftTopRightBottom", cls, cls, cls, cls);
                z1.f308900k = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            z1.f308901l = true;
        }
        Method method = z1.f308900k;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e16) {
                throw new RuntimeException(e16.getCause());
            }
        }
    }

    public static void c(View view, float f16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!x1.f308883b) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("setTransitionAlpha", Float.TYPE);
                x1.f308882a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            x1.f308883b = true;
        }
        Method method = x1.f308882a;
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(f16));
                return;
            } catch (IllegalAccessException unused2) {
                return;
            } catch (InvocationTargetException e16) {
                throw new RuntimeException(e16.getCause());
            }
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/transition/ViewUtilsApi19", "setTransitionAlpha", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "androidx/transition/ViewUtilsApi19", "setTransitionAlpha", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public static void d(View view, int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!f308877c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f308876b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f308877c = true;
        }
        Field field = f308876b;
        if (field != null) {
            try {
                f308876b.setInt(view, i16 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }
}
