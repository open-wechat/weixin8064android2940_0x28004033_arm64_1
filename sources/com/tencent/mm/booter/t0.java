package com.tencent.mm.booter;

import android.os.SystemClock;
import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f60662d;

    public t0(u0 u0Var) {
        this.f60662d = u0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (rg0.j1.b().m()) {
            if (x8.q1((Integer) rg0.j1.u().d().l(15, null)) == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "not init finish , do not post sync task", null);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = u0.f60668d;
            if (jCurrentTimeMillis - j16 <= 0 || jCurrentTimeMillis - j16 >= 10000) {
                u0.f60668d = jCurrentTimeMillis;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "begin post sync task", null);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                new PostSyncTaskEvent().e();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "end post sync task, cost=%d, Idle done", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                this.f60662d.a(3000L);
            }
        }
    }

    public String toString() {
        return super.toString() + "|doPostSyncTask";
    }
}
