package w5;

import android.content.Intent;
import android.os.PowerManager;
import d6.o;
import java.util.ArrayList;
import t5.a0;

/* loaded from: classes11.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f388988d;

    public g(k kVar) {
        this.f388988d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar;
        j jVar;
        synchronized (this.f388988d.f389001n) {
            k kVar2 = this.f388988d;
            kVar2.f389002o = (Intent) ((ArrayList) kVar2.f389001n).get(0);
        }
        Intent intent = this.f388988d.f389002o;
        if (intent != null) {
            String action = intent.getAction();
            int intExtra = this.f388988d.f389002o.getIntExtra("KEY_START_ID", 0);
            a0 a0VarC = a0.c();
            String str = k.f388993q;
            a0VarC.a(str, String.format("Processing command %s, %s", this.f388988d.f389002o, Integer.valueOf(intExtra)), new Throwable[0]);
            PowerManager.WakeLock wakeLockA = o.a(this.f388988d.f388994d, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
            try {
                a0.c().a(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                ie0.a.c(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                wakeLockA.acquire();
                ie0.a.f(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                k kVar3 = this.f388988d;
                kVar3.f388999i.c(kVar3.f389002o, intExtra, kVar3);
                a0.c().a(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                ie0.a.c(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLockA.release();
                ie0.a.f(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                kVar = this.f388988d;
                jVar = new j(kVar);
            } catch (Throwable th6) {
                try {
                    a0 a0VarC2 = a0.c();
                    String str2 = k.f388993q;
                    a0VarC2.b(str2, "Unexpected error in onHandleIntent", th6);
                    a0.c().a(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                    ie0.a.c(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    wakeLockA.release();
                    ie0.a.f(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    kVar = this.f388988d;
                    jVar = new j(kVar);
                } catch (Throwable th7) {
                    a0.c().a(k.f388993q, String.format("Releasing operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                    ie0.a.c(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    wakeLockA.release();
                    ie0.a.f(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    k kVar4 = this.f388988d;
                    kVar4.e(new j(kVar4));
                    throw th7;
                }
            }
            kVar.e(jVar);
        }
    }
}
