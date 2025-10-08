package rc5;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f344352a;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f344353b;

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f344354c;

    static {
        Object objB;
        Method declaredMethod;
        Method method = null;
        try {
            try {
                objB = f.b(f.a(null, "libcore.io.Libcore", null), "os", null);
            } catch (Throwable th6) {
                vc5.g.e(th6);
                objB = null;
            }
            f344352a = objB;
            Class<?>[] clsArr = {String.class};
            try {
                Class clsA = f.a(null, "libcore.io.Os", null);
                if (clsA != null) {
                    try {
                        if (!TextUtils.isEmpty("stat") && (declaredMethod = clsA.getDeclaredMethod("stat", clsArr)) != null) {
                            declaredMethod.setAccessible(true);
                            method = declaredMethod;
                        }
                    } catch (Throwable th7) {
                        vc5.g.e(th7);
                    }
                }
            } catch (Throwable th8) {
                vc5.g.e(th8);
            }
            f344353b = method;
            f344354c = true;
        } catch (Throwable unused) {
            f344354c = false;
        }
    }
}
