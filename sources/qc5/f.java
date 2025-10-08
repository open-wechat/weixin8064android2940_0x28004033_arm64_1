package qc5;

import java.io.File;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public abstract class f {
    public static boolean a(File file) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iIntValue;
        try {
            String absolutePath = file.getAbsolutePath();
            if (rc5.c.f344354c) {
                Object objInvoke = rc5.c.f344353b.invoke(rc5.c.f344352a, absolutePath);
                iIntValue = objInvoke == null ? 0 : ((Integer) rc5.f.b(objInvoke.getClass(), "st_mode", objInvoke)).intValue();
            }
            return (iIntValue & 2048) > 0;
        } catch (Exception e16) {
            vc5.g.e(e16);
            return false;
        }
    }

    public static boolean b() {
        String str = new String(rc5.a.b("/proc/mounts"));
        vc5.g.c("RiskScanner", "SetuidBitChecker mounts : ".concat(str));
        String[] strArrSplit = str.split("\n");
        int length = strArrSplit.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            String str2 = strArrSplit[i16];
            if (!str2.contains(" /system ")) {
                i16++;
            } else if (str2.contains(",nosuid")) {
                vc5.g.b("SetuidBitChecker : nosuid found");
                return true;
            }
        }
        return false;
    }
}
