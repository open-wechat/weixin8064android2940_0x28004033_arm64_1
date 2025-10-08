package wp4;

import android.content.Context;
import com.tencent.mm.booter.o;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import eo.h;

/* loaded from: classes6.dex */
public abstract class a {
    public static void a() {
        if (h.c(23)) {
            Context context = a3.f181960a;
            boolean z16 = false;
            int i16 = r4.H("sdcard_usable_report").getInt("ignore_battery_dialog_time", 0);
            m2.j("MicroMsg.BatteryUtil", "getIgnoreBatteryOptimizationsDialogTime() time=%s", Integer.valueOf(i16));
            if (i16 >= 3 || o.b(context)) {
                return;
            }
            m2.j("MicroMsg.BatteryUtil", "checkIgnoreBatteryOptimizations()", null);
            r4 r4VarH = r4.H("sdcard_usable_report");
            r4VarH.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i16 == 0) {
                try {
                    o.e();
                } catch (Exception e16) {
                    m2.j("MicroMsg.BatteryUtil", "checkIgnoreBatteryOptimizations() Exception:%s %s", e16.getClass().toString(), e16.getMessage());
                    z16 = true;
                }
                if (z16) {
                    return;
                }
                r4VarH.putLong("last_ignore_battery_dialog_time", jCurrentTimeMillis);
                r4VarH.putInt("ignore_battery_dialog_time", 1);
                return;
            }
            long j16 = r4.H("sdcard_usable_report").getLong("last_ignore_battery_dialog_time", jCurrentTimeMillis);
            long j17 = jCurrentTimeMillis - j16;
            m2.j("MicroMsg.BatteryUtil", "checkIgnoreBatteryOptimizations() last:%s diff:%s", Long.valueOf(j16), Long.valueOf(j17));
            if (i16 == 1) {
                if (j17 >= 86400000) {
                    try {
                        o.e();
                    } catch (Exception e17) {
                        m2.j("MicroMsg.BatteryUtil", "checkIgnoreBatteryOptimizations() Exception:%s %s", e17.getClass().toString(), e17.getMessage());
                        z16 = true;
                    }
                    if (z16) {
                        return;
                    }
                    r4VarH.putLong("last_ignore_battery_dialog_time", jCurrentTimeMillis);
                    r4VarH.putInt("ignore_battery_dialog_time", 2);
                    return;
                }
                return;
            }
            if (i16 != 2 || j17 < 604800000) {
                return;
            }
            try {
                o.e();
            } catch (Exception e18) {
                m2.j("MicroMsg.BatteryUtil", "checkIgnoreBatteryOptimizations() Exception:%s %s", e18.getClass().toString(), e18.getMessage());
                z16 = true;
            }
            if (z16) {
                return;
            }
            r4VarH.putLong("last_ignore_battery_dialog_time", jCurrentTimeMillis);
            r4VarH.putInt("ignore_battery_dialog_time", 3);
        }
    }
}
