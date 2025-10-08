package com.tencent.mm.feature.performance.scheduler;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i0 f63745d;

    public h0(i0 i0Var) {
        this.f63745d = i0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLockNewWakeLock;
        z zVar;
        u uVar;
        boolean zA = false;
        boolean z16 = this.f63745d.f63751e > 0;
        if (z16) {
            z16 = a3.f181960a.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0;
        }
        if (z16) {
            Object systemService = a3.f181960a.getSystemService("power");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, "VFS:Maintenance");
        } else {
            wakeLockNewWakeLock = null;
        }
        if (wakeLockNewWakeLock != null) {
            try {
                long j16 = this.f63745d.f63751e;
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(Long.valueOf(j16));
                ie0.a.d(wakeLockNewWakeLock, aVar.b(), "com/tencent/mm/feature/performance/scheduler/ScheduleConfig$runTaskAsync$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                je0.c.f279565a.set(aVar);
                long jLongValue = ((Long) aVar.a(0)).longValue();
                je0.c.a();
                wakeLockNewWakeLock.acquire(jLongValue);
                ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/feature/performance/scheduler/ScheduleConfig$runTaskAsync$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
            } catch (Throwable th6) {
                try {
                    m2.n("MicroMsg.BgScheduler", th6, "", new Object[0]);
                } finally {
                    if (wakeLockNewWakeLock != null && wakeLockNewWakeLock.isHeld()) {
                        PowerManager.WakeLock wakeLock = wakeLockNewWakeLock;
                        ie0.a.c(wakeLock, "com/tencent/mm/feature/performance/scheduler/ScheduleConfig$runTaskAsync$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                        wakeLockNewWakeLock.release();
                        ie0.a.f(wakeLock, "com/tencent/mm/feature/performance/scheduler/ScheduleConfig$runTaskAsync$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    }
                }
            }
        }
        zA = i0.a(this.f63745d);
        if (wakeLockNewWakeLock != null && wakeLockNewWakeLock.isHeld()) {
        }
        if (!zA || (zVar = this.f63745d.f63748b) == null || (uVar = zVar.f63783c) == null) {
            return;
        }
        oh5.g gVar = u.f63769c;
        ((r4) ((oh5.n) u.f63769c).getValue()).y(uVar.f63771b, System.currentTimeMillis());
    }
}
