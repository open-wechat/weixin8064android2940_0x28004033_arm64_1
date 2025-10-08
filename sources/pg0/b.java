package pg0;

import android.text.TextUtils;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import rd5.t0;

/* loaded from: classes6.dex */
public abstract class b {
    public static void a() {
        r4 r4VarH;
        String[] strArrB;
        synchronized (b.class) {
            if (Math.random() <= x8.F(qy1.d.g().j("clicfg_android_kara_behavior_report", String.valueOf(1.0d), true, true), 1.0d) && x8.F(qy1.d.g().j("clicfg_android_kara_behavior_report", String.valueOf(1.0d), true, true), 1.0d) >= 0.0d && (strArrB = (r4VarH = r4.H("MMKV_KARA_BEHAVIOR")).b()) != null) {
                for (String str : strArrB) {
                    String string = r4VarH.getString(str, "");
                    if (!TextUtils.isEmpty(string)) {
                        g0.INSTANCE.c(25579, str, string);
                        r4VarH.putString(str, "");
                    }
                }
            }
        }
    }

    public static void b(String str, int i16) {
        synchronized (b.class) {
            r4 r4VarH = r4.H("MMKV_KARA_BEHAVIOR");
            StringBuilder sb6 = new StringBuilder(r4VarH.getString(str, ""));
            sb6.append(i16);
            sb6.append("|");
            r4VarH.putString(str, sb6.toString()).commit();
            if (sb6.length() > 5120) {
                m2.j("Kara.KaraBehaviorReport", "content too long !!! %d", Integer.valueOf(sb6.length()));
                ((t0) t0.f344539d).p(new a());
            }
        }
    }
}
