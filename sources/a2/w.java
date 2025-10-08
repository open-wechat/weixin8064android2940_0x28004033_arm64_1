package a2;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f748a = new w();

    /* renamed from: b, reason: collision with root package name */
    public static Method f749b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f750c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f751d;

    public final void a(Canvas canvas, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 29) {
            x.f752a.a(canvas, z16);
            return;
        }
        if (!f751d) {
            try {
                if (i16 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f749b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f750c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f749b = Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);
                    f750c = Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);
                }
                Method method2 = f749b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f750c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f751d = true;
        }
        if (z16) {
            try {
                Method method4 = f749b;
                if (method4 != null) {
                    kotlin.jvm.internal.o.d(method4);
                    method4.invoke(canvas, new Object[0]);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z16 || (method = f750c) == null) {
            return;
        }
        kotlin.jvm.internal.o.d(method);
        method.invoke(canvas, new Object[0]);
    }
}
