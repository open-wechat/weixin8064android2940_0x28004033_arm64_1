package hr4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.recoveryv2.RecoveryCrash$Record;

/* loaded from: classes11.dex */
public abstract class g extends a {
    @Override // hr4.h
    public void a(Context context, j jVar) {
        String str;
        Intent intent;
        Class<?> clsD = ((d) this).f264582b.d();
        if (clsD == null) {
            clsD = null;
        }
        if (clsD == null) {
            o0.a(4, "MicroMsg.recovery.callback", "can not get target service, skip");
            return;
        }
        try {
            Intent intent2 = new Intent();
            intent2.setClass(context, clsD);
            intent2.putExtra("extra_crash_count", jVar.f264596d.f264602a);
            jVar.a();
            RecoveryCrash$Record recoveryCrash$Record = new RecoveryCrash$Record();
            recoveryCrash$Record.f181735d = jVar.f264596d.f264602a;
            recoveryCrash$Record.f181736e = jVar.f264593a;
            recoveryCrash$Record.f181737f = jVar.f264594b;
            intent2.putExtra("extra_crash_record", recoveryCrash$Record);
            try {
                context.startService(intent2);
                w wVar = new w(context, "recovery_statistic");
                wVar.e();
                int i16 = wVar.getInt("crash_count", 0);
                boolean z16 = wVar.getBoolean("launch_recovery", false);
                intent = intent2;
                try {
                    boolean z17 = wVar.getBoolean("launch_recovery_real", false);
                    boolean z18 = wVar.getBoolean("recover_from_crash", false);
                    int i17 = wVar.getInt("recovery_status", -1);
                    int i18 = wVar.getInt("recovery_from", 0);
                    int i19 = wVar.getInt("recover_internal_status", 0);
                    wVar.getInt("recover_launch_mode", 0);
                    long j16 = wVar.getLong("recover_running_time", 0L);
                    boolean z19 = wVar.getBoolean("recover_is_discard", false);
                    String string = wVar.getString("recover_app_ver", "");
                    wVar.g("crash_count", i16);
                    wVar.putBoolean("launch_recovery", z16);
                    wVar.putBoolean("launch_recovery_real", z17);
                    wVar.putBoolean("recover_from_crash", z18);
                    wVar.g("recovery_status", i17);
                    wVar.g("recovery_from", i18);
                    wVar.g("recover_internal_status", i19);
                    wVar.g("recover_launch_mode", 2);
                    wVar.g("recover_running_time", j16);
                    wVar.putBoolean("recover_is_discard", z19);
                    wVar.putString("recover_app_ver", string);
                    wVar.h();
                } catch (Exception e16) {
                    e = e16;
                    str = "MicroMsg.recovery.callback";
                    try {
                        o0.a(5, str, "start service fail + " + e.getMessage() + ", try bind service");
                        try {
                            context.bindService(intent, new f(this), 1);
                        } catch (Exception e17) {
                            e = e17;
                            q0.a(str, "start service fail", e);
                        }
                    } catch (Exception e18) {
                        e = e18;
                    }
                }
            } catch (Exception e19) {
                e = e19;
                intent = intent2;
            }
        } catch (Exception e26) {
            e = e26;
            str = "MicroMsg.recovery.callback";
        }
    }
}
