package tc5;

import java.lang.reflect.InvocationTargetException;
import wk5.i0;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f363608a = new c();

    public static final boolean b() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        c cVar = f363608a;
        String strA = cVar.a("ro.build.freeme.label");
        String strA2 = cVar.a("ro.build.freemeos_label");
        if (!(strA != null && i0.n(strA, "FreemeOS", true))) {
            if (!(strA2 != null && i0.n(strA2, "FreemeOS", true))) {
                return false;
            }
        }
        return true;
    }

    public final String a(String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object objInvoke = cls.getMethod("get", String.class).invoke(cls, str);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
