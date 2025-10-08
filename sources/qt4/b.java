package qt4;

import android.content.Context;
import android.os.Build;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a */
    public static Boolean f340146a;

    /* renamed from: b */
    public static Boolean f340147b;

    /* renamed from: c */
    public static String f340148c;

    public static String a() throws ClassNotFoundException {
        if (!x8.K0(f340148c)) {
            return f340148c;
        }
        String str = Platform.UNKNOWN;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.build.version.emui", Platform.UNKNOWN);
        } catch (Exception e16) {
            m2.e("MicroMsg.Vendor.Huawei", "getProperty() Exception:%s", e16.getMessage());
        }
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase();
        f340148c = lowerCase;
        return lowerCase;
    }

    public static boolean b(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(clsLoadClass, new Object[0])).booleanValue();
        } catch (Throwable th6) {
            m2.n("MicroMsg.Vendor.Huawei", th6, "hasCutOut call failed.", new Object[0]);
            return false;
        }
    }

    public static boolean c() {
        if (f340146a == null) {
            String str = Build.BRAND;
            m2.j("MicroMsg.Vendor.Huawei", "Build.BRAND = %s", str);
            if ("HONOR".equalsIgnoreCase(str) || "HUAWEI".equalsIgnoreCase(str)) {
                f340146a = Boolean.TRUE;
            } else {
                f340146a = Boolean.FALSE;
            }
        }
        return f340146a.booleanValue();
    }

    public static boolean d() {
        if (f340147b == null) {
            String str = Build.BRAND;
            m2.j("MicroMsg.Vendor.Huawei", "Build.BRAND = %s", str);
            if ("HUAWEI".equalsIgnoreCase(str)) {
                f340147b = Boolean.TRUE;
            } else if ("HONOR".equalsIgnoreCase(str)) {
                m2.j("MicroMsg.Vendor.Huawei", "Build.MANUFACTURER = %s", Build.MANUFACTURER);
                f340147b = Boolean.valueOf(!"HONOR".equalsIgnoreCase(r0));
            } else {
                f340147b = Boolean.FALSE;
            }
        }
        return f340147b.booleanValue();
    }
}
