package com.tencent.mm.sdk.platformtools;

import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.repairer.config.chatting.RepairerConfigChattingAnimSyncBarrier;

/* loaded from: classes9.dex */
public class r3 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f182462a;

    public static void b(boolean z16) {
        f182462a = z16;
        m2.j("MicroMsg.MMHandlerAsync", "sIsDuringSyncBarrierTimeSpan = %s", Boolean.valueOf(f182462a));
    }

    public static boolean c() {
        return qy1.d.g().c(new RepairerConfigChattingAnimSyncBarrier()) == 1;
    }

    public boolean d(Runnable runnable) {
        return e(runnable, SystemClock.uptimeMillis());
    }

    public final boolean e(Runnable runnable, long j16) {
        if (!c() || !f182462a) {
            return postAtTime(runnable, j16);
        }
        Message messageObtainMessage = obtainMessage(-16711936, runnable);
        messageObtainMessage.setAsynchronous(true);
        return sendMessageAtTime(messageObtainMessage, j16);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == -16711936) {
            Object obj = message.obj;
            if (obj instanceof Runnable) {
                ((Runnable) obj).run();
            }
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.q3, xd5.a
    public boolean post(Runnable runnable) {
        return d(runnable);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3, xd5.a
    public boolean postAtFrontOfQueue(Runnable runnable) {
        return e(runnable, 0L);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3, xd5.a
    public boolean postDelayed(Runnable runnable, long j16) {
        if (j16 < 0) {
            j16 = 0;
        }
        return e(runnable, SystemClock.uptimeMillis() + j16);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3, xd5.a
    public void removeCallbacks(Runnable runnable) {
        removeMessages(-16711936, runnable);
        super.removeCallbacks(runnable);
    }
}
