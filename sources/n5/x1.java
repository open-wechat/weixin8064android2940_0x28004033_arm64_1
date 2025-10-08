package n5;

import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public abstract class x1 extends a2 {

    /* renamed from: a, reason: collision with root package name */
    public static Method f308882a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f308883b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f308884c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f308885d;

    @Override // n5.a2
    public float a(View view) throws NoSuchMethodException, SecurityException {
        if (!f308885d) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("getTransitionAlpha", new Class[0]);
                f308884c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f308885d = true;
        }
        Method method = f308884c;
        if (method != null) {
            try {
                return ((Float) method.invoke(view, new Object[0])).floatValue();
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e16) {
                throw new RuntimeException(e16.getCause());
            }
        }
        return super.a(view);
    }
}
