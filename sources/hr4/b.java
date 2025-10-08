package hr4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.tencent.mm.recoveryv2.RecoveryCrash$Record;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public abstract class b extends a {

    /* renamed from: b, reason: collision with root package name */
    public boolean f264568b = false;

    @Override // hr4.h
    public void a(Context context, j jVar) {
        String str;
        Intent intent = new Intent();
        Class<?> clsC = ((c) this).f264580c.c();
        if (clsC == null) {
            clsC = null;
        }
        if (clsC == null) {
            o0.a(4, "MicroMsg.recovery.callback", "can not get target activity, skip");
            return;
        }
        try {
            o0.a(4, "MicroMsg.recovery.callback", "start recovery activity, target = ".concat(clsC.getName()));
            intent.setClass(context, clsC);
            intent.putExtra("extra_crash_count", jVar.f264596d.f264602a);
            jVar.a();
            RecoveryCrash$Record recoveryCrash$Record = new RecoveryCrash$Record();
            recoveryCrash$Record.f181735d = jVar.f264596d.f264602a;
            try {
                recoveryCrash$Record.f181736e = jVar.f264593a;
                recoveryCrash$Record.f181737f = jVar.f264594b;
                intent.putExtra("extra_crash_record", recoveryCrash$Record);
                intent.addFlags(276824064);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                str = "MicroMsg.recovery.callback";
                try {
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/recoveryv2/RecoveryCallback$ActivityRecoveryCallback", "onRecovery", "(Landroid/content/Context;Lcom/tencent/mm/recoveryv2/RecoveryCrash;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/recoveryv2/RecoveryCallback$ActivityRecoveryCallback", "onRecovery", "(Landroid/content/Context;Lcom/tencent/mm/recoveryv2/RecoveryCrash;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    this.f264568b = true;
                    w wVar = new w(context, "recovery_statistic");
                    wVar.e();
                    int i16 = wVar.getInt("crash_count", 0);
                    boolean z16 = wVar.getBoolean("launch_recovery", false);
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
                    wVar.g("recover_launch_mode", 1);
                    wVar.g("recover_running_time", j16);
                    wVar.putBoolean("recover_is_discard", z19);
                    wVar.putString("recover_app_ver", string);
                    wVar.h();
                } catch (Exception e16) {
                    e = e16;
                    q0.a(str, "start activity fail", e);
                }
            } catch (Exception e17) {
                e = e17;
                str = "MicroMsg.recovery.callback";
            }
        } catch (Exception e18) {
            e = e18;
            str = "MicroMsg.recovery.callback";
        }
    }

    @Override // hr4.a, hr4.h
    public void b(Context context, j jVar) {
        if (!this.f264568b) {
            o0.a(5, "MicroMsg.recovery.callback", "do NOT suicide, bcs launching activity fail");
            return;
        }
        o0.a(4, "MicroMsg.recovery.callback", "suicide when launch recovery activity");
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/recoveryv2/RecoveryUtils$Internals", "killProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/recoveryv2/RecoveryUtils$Internals", "killProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/recoveryv2/RecoveryUtils$Internals", "killProcess", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/mm/recoveryv2/RecoveryUtils$Internals", "killProcess", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
    }
}
