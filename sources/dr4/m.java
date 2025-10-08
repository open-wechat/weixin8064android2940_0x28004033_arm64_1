package dr4;

import hr4.u;
import hr4.w;
import java.io.File;

/* loaded from: classes11.dex */
public class m extends ye5.b {
    @Override // ye5.b, ye5.d
    public void d(File file, int i16) {
        super.d(file, i16);
        u.b("MicroMsg.recovery.operator", "#onPatchPackageCheckFail, code = " + i16, new Object[0]);
        int iAbs = i16 != 0 ? Math.abs(i16) + 10 : 0;
        w wVar = new w(this.f435261a, "recovery_statistic");
        wVar.e();
        int i17 = wVar.getInt("crash_count", 0);
        boolean z16 = wVar.getBoolean("launch_recovery", false);
        boolean z17 = wVar.getBoolean("launch_recovery_real", false);
        boolean z18 = wVar.getBoolean("recover_from_crash", false);
        wVar.getInt("recovery_status", -1);
        int i18 = wVar.getInt("recovery_from", 0);
        int i19 = wVar.getInt("recover_internal_status", 0);
        int i26 = wVar.getInt("recover_launch_mode", 0);
        long j16 = wVar.getLong("recover_running_time", 0L);
        wVar.getBoolean("recover_is_discard", false);
        String string = wVar.getString("recover_app_ver", "");
        wVar.g("crash_count", i17);
        wVar.putBoolean("launch_recovery", z16);
        wVar.putBoolean("launch_recovery_real", z17);
        wVar.putBoolean("recover_from_crash", z18);
        wVar.putInt("recovery_status", iAbs);
        wVar.putInt("recovery_from", i18);
        wVar.putInt("recover_internal_status", i19);
        wVar.putInt("recover_launch_mode", i26);
        wVar.putLong("recover_running_time", j16);
        wVar.putBoolean("recover_is_discard", false);
        wVar.putString("recover_app_ver", string);
        wVar.c();
    }
}
