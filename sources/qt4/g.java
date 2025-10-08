package qt4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public abstract class g {
    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            try {
                try {
                    Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
                    return ((Boolean) clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 32)).booleanValue();
                } catch (ClassNotFoundException unused) {
                    m2.e("MicroMsg.Vendor.Vivo", "hasCutOut, ClassNotFoundException!!", null);
                    return false;
                } catch (IllegalAccessException unused2) {
                    m2.e("MicroMsg.Vendor.Vivo", "hasCutOut, IllegalAccessException!!", null);
                    return false;
                }
            } catch (NoSuchMethodException unused3) {
                m2.e("MicroMsg.Vendor.Vivo", "hasCutOut, NoSuchMethodException!!", null);
                return false;
            } catch (InvocationTargetException unused4) {
                m2.e("MicroMsg.Vendor.Vivo", "hasCutOut, InvocationTargetException!!", null);
                return false;
            }
        } catch (Throwable unused5) {
            return false;
        }
    }
}
