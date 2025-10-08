package com.tencent.mm.booter;

import android.os.Looper;
import com.tencent.mars.comm.WakerLock;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes9.dex */
public class u0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public static long f60668d;

    public final void a(long j16) {
        if (((r4) com.tencent.mm.network.u2.j()).getBoolean("is_in_notify_mode", false)) {
            new q3(Looper.myLooper()).postDelayed(new s0(this), j16);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Set set;
        long jHashCode = n1Var.hashCode();
        if (n1Var.getType() == 268369922) {
            jHashCode = ((dv0.p0) n1Var).f216400f;
        }
        try {
            Lock lock = NotifyReceiver.f60352d;
            ((ReentrantLock) lock).lock();
            synchronized (NotifyReceiver.f60354f) {
                Object[] objArr = new Object[4];
                objArr[0] = Integer.valueOf(n1Var.getType());
                objArr[1] = Long.valueOf(jHashCode);
                set = NotifyReceiver.f60351c;
                objArr[2] = Boolean.valueOf(((HashSet) set).contains(Long.valueOf(jHashCode)));
                WakerLock wakerLock = NotifyReceiver.f60350b;
                objArr[3] = Boolean.valueOf(wakerLock != null ? wakerLock.isLocking() : false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "NotifyReceiver onSceneEnd type:%d syncHash: %d hashInMemo: %b isLocking: %b", objArr);
            }
            ((HashSet) set).remove(Long.valueOf(jHashCode));
            try {
                ((ReentrantLock) lock).unlock();
            } catch (Exception unused) {
            }
            try {
                Lock lock2 = NotifyReceiver.f60352d;
                ((ReentrantLock) lock2).lock();
                Set set2 = NotifyReceiver.f60351c;
                if (((HashSet) set2).isEmpty()) {
                    synchronized (NotifyReceiver.f60354f) {
                        try {
                            WakerLock wakerLock2 = NotifyReceiver.f60350b;
                            if (wakerLock2 != null) {
                                wakerLock2.unLock();
                            }
                        } finally {
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "all scene done, unlock wakelock.", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "rest %d scene undone, keep wakelock.", Integer.valueOf(((HashSet) set2).size()));
                }
                try {
                    ((ReentrantLock) lock2).unlock();
                } catch (Exception unused2) {
                }
                if (n1Var.getType() == 138 && rg0.j1.b().m()) {
                    Looper.myQueue().addIdleHandler(new r0(this));
                    if (i16 == 0 && i17 == 0 && nt0.b.b()) {
                        try {
                            rg0.j1.i();
                            nt0.b bVar = rg0.j1.b().f345547e;
                            long j16 = bVar.f314092b;
                            if (j16 > -1) {
                                bVar.f314092b = j16 + 1;
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfoCacheInWorker", "countNormalCgi :%s ", Long.valueOf(bVar.f314092b));
                            long j17 = bVar.f314092b;
                            if (j17 == 2 || j17 == 5) {
                                ql3.f fVar = ql3.f.INSTANCE;
                                fVar.idkeyStat(226L, j17 == 2 ? 37L : 38L, 1L, false);
                                fVar.c(11098, 2001, Long.valueOf(bVar.f314092b));
                            }
                        } catch (Throwable th6) {
                            boolean z16 = x8.f182599a;
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfoCacheInWorker", "tryBackupToWorker Exception:%s", c4.c(th6));
                        }
                    }
                }
                a(7000L);
            } finally {
            }
        } finally {
        }
    }
}
