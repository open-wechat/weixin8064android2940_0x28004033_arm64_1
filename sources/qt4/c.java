package qt4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f340149a;

    public static final boolean a() {
        Boolean bool;
        Boolean bool2 = f340149a;
        if (bool2 != null) {
            o.d(bool2);
            return bool2.booleanValue();
        }
        try {
            Class<?> cls = Class.forName("com.huawei.android.os.SystemPropertiesEx");
            Object objInvoke = cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(cls.newInstance(), "ro.config.hw_magic_window_enable", Boolean.FALSE);
            o.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        } catch (Throwable th6) {
            m2.s("MicroMsg.HuaweiKt", "hasHuaweiMagicWindowFeature: " + th6.getMessage(), null);
            bool = Boolean.FALSE;
        }
        f340149a = bool;
        o.d(bool);
        return bool.booleanValue();
    }
}
