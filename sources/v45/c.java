package v45;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import g4.a3;
import g4.b3;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class c {
    public static final void a(Window window, b styleInfo) {
        Integer num;
        o.g(window, "<this>");
        o.g(styleInfo, "styleInfo");
        new b3(window, window.getDecorView());
        window.setStatusBarColor(styleInfo.f378344c);
        window.setNavigationBarColor(styleInfo.f378345d);
        a aVar = styleInfo.f378350i;
        if (aVar != null) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(window.getDecorView(), new Object[0]);
                Field declaredField = objInvoke.getClass().getDeclaredField("mWindowAttributes");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(objInvoke);
                o.e(obj, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) obj;
                Field declaredField2 = layoutParams.getClass().getDeclaredField("privateFlags");
                declaredField2.setAccessible(true);
                declaredField2.set(layoutParams, Integer.valueOf(aVar.f378340a));
                Field declaredField3 = layoutParams.getClass().getDeclaredField("insetsFlags");
                declaredField3.setAccessible(true);
                Object obj2 = declaredField3.get(layoutParams);
                Field declaredField4 = obj2.getClass().getDeclaredField("appearance");
                declaredField4.setAccessible(true);
                declaredField4.set(obj2, Integer.valueOf(aVar.f378341b));
            } catch (Throwable unused) {
            }
        }
        window.getDecorView().setSystemUiVisibility(styleInfo.f378342a);
        window.setFlags(styleInfo.f378343b, -1);
        if (Build.VERSION.SDK_INT < 26 || (num = styleInfo.f378349h) == null) {
            return;
        }
        window.setColorMode(num.intValue());
    }

    public static final b b(Window window, boolean z16) {
        WindowInsetsController insetsController;
        o.g(window, "<this>");
        try {
            a3 a3Var = new b3(window, window.getDecorView()).f235877a;
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
            int i16 = systemUiVisibility & 8192;
            int i17 = Build.VERSION.SDK_INT;
            return new b(systemUiVisibility, window.getAttributes().flags, window.getStatusBarColor(), window.getNavigationBarColor(), (i17 < 30 || (insetsController = window.getInsetsController()) == null) ? null : Integer.valueOf(insetsController.getSystemBarsAppearance()), a3Var.c(), a3Var.b(), i17 >= 26 ? Integer.valueOf(window.getColorMode()) : null, c(window), (m2.k() || z16) ? d(window) : null);
        } catch (Throwable th6) {
            m2.n("WindowStyleInfo", th6, "getStyleInfo err", new Object[0]);
            return new b(0, 0, 0, 0, null, false, false, null, null, null, 1023, null);
        }
    }

    public static final a c(Window window) {
        o.g(window, "<this>");
        try {
            Method declaredMethod = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(window.getDecorView(), new Object[0]);
            Field declaredField = objInvoke.getClass().getDeclaredField("mWindowAttributes");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objInvoke);
            o.e(obj, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) obj;
            Field declaredField2 = layoutParams.getClass().getDeclaredField("privateFlags");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(layoutParams);
            o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj2).intValue();
            Field declaredField3 = layoutParams.getClass().getDeclaredField("insetsFlags");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(layoutParams);
            Field declaredField4 = obj3.getClass().getDeclaredField("appearance");
            declaredField4.setAccessible(true);
            Object obj4 = declaredField4.get(obj3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
            return new a(iIntValue, ((Integer) obj4).intValue());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final String d(Window window) {
        o.g(window, "<this>");
        try {
            Method declaredMethod = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(window.getDecorView(), new Object[0]);
            Field declaredField = objInvoke.getClass().getDeclaredField("mWindowAttributes");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objInvoke);
            o.e(obj, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            return ((WindowManager.LayoutParams) obj).toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
