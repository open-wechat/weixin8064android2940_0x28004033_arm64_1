package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f7289a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f7290b = new HashMap();

    public static j a(Constructor constructor, Object obj) {
        try {
            s.e.a(constructor.newInstance(obj));
            return null;
        } catch (IllegalAccessException e16) {
            throw new RuntimeException(e16);
        } catch (InstantiationException e17) {
            throw new RuntimeException(e17);
        } catch (InvocationTargetException e18) {
            throw new RuntimeException(e18);
        }
    }

    public static String b(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int c(java.lang.Class r12) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.c0.c(java.lang.Class):int");
    }
}
