package h7;

import android.os.HapticPlayer;

/* loaded from: classes9.dex */
public interface e {
    static boolean a(int i16) {
        boolean z16 = true;
        if (i16 == 0) {
            return true;
        }
        if (i16 == 1) {
            try {
                return HapticPlayer.isAvailable();
            } catch (Throwable unused) {
                return false;
            }
        }
        if (i16 != 2) {
            return false;
        }
        try {
            if (2 == ((Integer) Class.forName("android.os.RichTapVibrationEffect").getMethod("checkIfRichTapSupport", new Class[0]).invoke(null, new Object[0])).intValue()) {
                return false;
            }
        } catch (Exception unused2) {
            z16 = false;
        }
        return z16;
    }
}
