package wi;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f392171a;

    static {
        try {
            Class.forName("com.oplus.util.OplusHoraeThermalHelper").getDeclaredMethod("getInstance", new Class[0]);
            f392171a = true;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            f392171a = false;
        }
    }

    public static float a() {
        if (!f392171a) {
            return -1.0f;
        }
        try {
            Class<?> cls = Class.forName("com.oplus.util.OplusHoraeThermalHelper");
            return ((Float) cls.getDeclaredMethod("getCurrentThermal", new Class[0]).invoke(cls.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0])).floatValue();
        } catch (Throwable th6) {
            m2.s("", "getCurrentThermal failed: " + th6.getMessage(), null);
            return -1.0f;
        }
    }
}
