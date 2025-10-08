package com.tencent.mm.booter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.os.SystemClock;

/* loaded from: classes10.dex */
public class MMReceivers$BootReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f60346a = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long applicationStartElapsedTime = jElapsedRealtime - com.tencent.mm.app.z.f51270a.getApplicationStartElapsedTime();
        Process.myPid();
        boolean zS = com.tencent.mm.sdk.platformtools.a3.s();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BootReceiver", "system booted, pid=" + Process.myPid() + ", isPushProc=" + zS + ", durationMs=" + applicationStartElapsedTime + ", elapsedRealtimeMs=" + jElapsedRealtime, null);
        if (nl.o.a() || (nl.o.g() && nl.o.j(false, 1, null))) {
            ((rd5.t0) rd5.t0.f344539d).j(new Runnable() { // from class: com.tencent.mm.booter.MMReceivers$BootReceiver$$a
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = MMReceivers$BootReceiver.f60346a;
                    zn.a.a(10000, "CompatProfiler", null, null, "booted", String.valueOf(applicationStartElapsedTime), String.valueOf(jElapsedRealtime));
                }
            }, 5000L);
        }
        if (!zS) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BootReceiver", "just do nothing when receive BOOT_COMPLETED in non-push proc", null);
        } else {
            if (n.a(context, "auto", true)) {
                return;
            }
            MMReceivers$AlarmReceiver.c(context);
            com.tencent.mm.sdk.platformtools.m2.b();
        }
    }
}
