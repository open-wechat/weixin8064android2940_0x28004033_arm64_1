package n5;

import android.graphics.Matrix;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public abstract class y1 extends x1 {

    /* renamed from: e, reason: collision with root package name */
    public static Method f308892e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f308893f;

    /* renamed from: g, reason: collision with root package name */
    public static Method f308894g;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f308895h;

    /* renamed from: i, reason: collision with root package name */
    public static Method f308896i;

    /* renamed from: j, reason: collision with root package name */
    public static boolean f308897j;

    @Override // n5.a2
    public void b(View view, Matrix matrix) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!f308893f) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("transformMatrixToGlobal", Matrix.class);
                f308892e = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f308893f = true;
        }
        Method method = f308892e;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e16) {
                throw new RuntimeException(e16.getCause());
            }
        }
    }

    @Override // n5.a2
    public void c(View view, Matrix matrix) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!f308895h) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("transformMatrixToLocal", Matrix.class);
                f308894g = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f308895h = true;
        }
        Method method = f308894g;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e16) {
                throw new RuntimeException(e16.getCause());
            }
        }
    }
}
