package rc5;

import android.content.Context;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public abstract class f {
    public static Class a(Context context, String str, Object obj) {
        Class<?> clsLoadClass;
        try {
            try {
                clsLoadClass = context != null ? context.getClassLoader().loadClass(str) : Class.forName(str);
            } catch (Throwable th6) {
                vc5.g.e(th6);
                clsLoadClass = null;
            }
            if (clsLoadClass == null && obj != null) {
                clsLoadClass = obj.getClass().getClassLoader().loadClass(str);
            }
            if (clsLoadClass == null) {
                return null;
            }
            return clsLoadClass;
        } catch (Throwable th7) {
            vc5.g.e(th7);
            return null;
        }
    }

    public static Object b(Class cls, String str, Object obj) {
        Field declaredField;
        if (cls == null) {
            declaredField = null;
        } else {
            try {
                try {
                    declaredField = cls.getDeclaredField(str);
                } catch (Throwable th6) {
                    vc5.g.e(th6);
                }
                if (declaredField == null) {
                    declaredField = null;
                } else {
                    declaredField.setAccessible(true);
                }
            } catch (Throwable th7) {
                vc5.g.e(th7);
                return null;
            }
        }
        if (declaredField == null) {
            return null;
        }
        return declaredField.get(obj);
    }
}
