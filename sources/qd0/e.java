package qd0;

import android.os.Build;
import android.os.Process;
import com.tencent.tinker.entry.ApplicationLike;

/* loaded from: classes6.dex */
public class e extends b {
    @Override // qd0.b
    public int b(ApplicationLike applicationLike) {
        boolean zIsIsolated;
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 27 || i16 > 28 || !"vivo".equalsIgnoreCase(Build.MANUFACTURER)) {
            return 0;
        }
        try {
            if (i16 >= 28) {
                zIsIsolated = Process.isIsolated();
            } else {
                int iMyUid = Process.myUid() % 100000;
                zIsIsolated = (iMyUid >= 99000 && iMyUid <= 99999) || (iMyUid >= 90000 && iMyUid <= 98999);
            }
            if (!zIsIsolated) {
                applicationLike.getApplication().getSharedPreferences("bs_probe", 0);
            }
            return 0;
        } catch (Throwable th6) {
            if (th6 instanceof RuntimeException) {
                throw th6;
            }
            throw new IllegalStateException(th6);
        }
    }

    @Override // qd0.b
    public String c() {
        return "blackscreen-avoidance";
    }
}
