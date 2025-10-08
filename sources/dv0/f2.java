package dv0;

import com.tencent.mars.comm.WakerLock;
import com.tencent.mm.autogen.events.BroadcastEvent;
import com.tencent.mm.autogen.events.BypNewSyncEvent;
import com.tencent.mm.autogen.events.FinderSyncEvent;
import com.tencent.mm.autogen.events.OpenIMSyncEvent;
import com.tencent.mm.autogen.events.SnsSyncEvent;
import com.tencent.mm.autogen.events.StorySyncEvent;
import com.tencent.mm.repairer.config.msgsync.RepairerConfigNotifyDataCheck;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import tq4.nh;
import wq4.ml4;

/* loaded from: classes10.dex */
public class f2 {

    /* renamed from: a */
    public final yy0.q1 f216303a = new yy0.q1("clicfg_sync_service_threadpool_enable");

    /* renamed from: b */
    public final Queue f216304b = new ConcurrentLinkedQueue();

    /* renamed from: c */
    public final Queue f216305c = new ConcurrentLinkedQueue();

    /* renamed from: d */
    public final HashMap f216306d = new HashMap();

    /* renamed from: e */
    public w f216307e = null;

    /* renamed from: f */
    public long f216308f = 0;

    /* renamed from: g */
    public WakerLock f216309g = null;

    /* renamed from: h */
    public final j2 f216310h = new j2(new h2(this));

    public static void b(String str, boolean z16) {
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncService", "ASSERT now msg:%s", str);
        nh5.a.h(str);
        throw null;
    }

    public final void a(final w wVar) {
        if (b1.b()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncService", "tryStart dkinit never do sync before init done :%s ", wVar);
            return;
        }
        Runnable runnable = new Runnable() { // from class: dv0.f2$$b
            @Override // java.lang.Runnable
            public final void run() {
                f2 f2Var = this.f216313d;
                w wVar2 = wVar;
                if (wVar2 != null) {
                    f2Var.getClass();
                    if (wVar2 instanceof gv0.d) {
                        ((ConcurrentLinkedQueue) f2Var.f216305c).add(wVar2);
                    } else {
                        ((ConcurrentLinkedQueue) f2Var.f216304b).add(wVar2);
                    }
                }
                f2Var.d(null);
            }
        };
        yy0.q1 q1Var = this.f216303a;
        q1Var.getClass();
        q1Var.a(runnable, 0L, true);
    }

    public int c(long j16, int i16, String str, ml4 ml4Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "dealWithSelector selector:%d aiScene:%d xml:%s ", Long.valueOf(j16), Integer.valueOf(i16), str);
        if ((256 & j16) != 0) {
            new SnsSyncEvent().e();
        }
        if ((2097152 & j16) != 0) {
            new OpenIMSyncEvent().e();
        }
        if ((128 & j16) != 0) {
            new StorySyncEvent().e();
        }
        if ((16777216 & j16) != 0) {
            new FinderSyncEvent().e();
        }
        if ((32 & j16) != 0) {
            new BypNewSyncEvent().e();
        }
        long j17 = j16 & (-16777217) & (-33) & (-257) & (-2097153) & 95;
        int iHashCode = 0;
        if (j17 != 0 && rg0.j1.a() && rg0.j1.u().d() != null) {
            boolean z16 = !rg0.m.s() && rg0.j1.a();
            rg0.j1.u().d().w(8196, Long.valueOf(j17));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "dealWithSelector ContinueFlag:%s cu:%s", Long.valueOf(j17), Boolean.valueOf(z16));
            if (z16) {
                gv0.c cVar = new gv0.c(this, i16, 7, false, ml4Var);
                a(cVar);
                iHashCode = cVar.hashCode();
            } else {
                a1 a1Var = new a1(i16);
                int iHashCode2 = a1Var.hashCode();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "dealWithSelector syncHash: %d", Integer.valueOf(iHashCode2));
                if (rg0.j1.n().f345592b.h(a1Var, 0)) {
                    iHashCode = iHashCode2;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SyncService", "dealWithSelector doScene failed, hash: %d, zero hash will be return.", Integer.valueOf(iHashCode2));
                }
            }
        }
        if (!x8.K0(str)) {
            BroadcastEvent broadcastEvent = new BroadcastEvent();
            dl.e1 e1Var = broadcastEvent.f51360g;
            e1Var.f212672a = 3;
            e1Var.f212673b = str;
            broadcastEvent.e();
        }
        return iHashCode;
    }

    public void d(w wVar) {
        String string;
        if (wVar == null) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int length = stackTrace.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    string = "<native>";
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i16];
                if (!stackTraceElement.getClassName().contains(f2.class.getName())) {
                    string = stackTraceElement.toString();
                    break;
                }
                i16++;
            }
        } else {
            string = wVar.getClass().getName();
        }
        e(wVar, string);
    }

    public final void e(final w wVar, String str) {
        Object[] objArr = new Object[2];
        objArr[0] = wVar != null ? wVar : "null";
        objArr[1] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "doLoop %s, from=%s", objArr);
        Runnable runnable = new Runnable() { // from class: dv0.f2$$a
            /* JADX WARN: Removed duplicated region for block: B:100:0x03bc  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x0316  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x034e  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 1000
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: dv0.f2$$a.run():void");
            }
        };
        yy0.q1 q1Var = this.f216303a;
        q1Var.getClass();
        q1Var.a(runnable, 0L, true);
    }

    public final boolean f(w wVar, Queue queue, String str) {
        if (wVar == null || !wVar.v(queue)) {
            return false;
        }
        synchronized (this) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "wakelock tag:%s syncWakerLock:%s", str, this.f216309g);
            if (this.f216309g == null) {
                this.f216309g = new WakerLock(a3.f181960a, "MicroMsg.SyncService", new g2(this));
            }
            b("lock", !this.f216309g.isLocking());
            if (!vs4.c.f385905a) {
                this.f216309g.lock(30000L, str);
            }
        }
        this.f216307e = wVar;
        boolean z16 = x8.f182599a;
        this.f216308f = System.currentTimeMillis();
        return true;
    }

    public void g(nh nhVar, int i16, ml4 ml4Var) {
        boolean z16 = false;
        if (!(qy1.d.g().c(new RepairerConfigNotifyDataCheck()) == 1 ? !b0.f216263a ? b0.f216264b : false : true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "notify data check false, can not handle notify data", null);
            if (qy1.d.g().c(new RepairerConfigNotifyDataCheck()) == 1 && !b0.f216263a && !b0.f216264b) {
                z16 = true;
            }
            if (z16) {
                h(12);
                return;
            }
            return;
        }
        if (!rg0.m.s() && rg0.j1.a()) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "triggerNotifyDataSync checkUse:%s resp:%s syncflag:%s recvtime:%s", Boolean.valueOf(z16), nhVar, Integer.valueOf(i16), Long.valueOf(ml4Var.f405007e));
        if (z16) {
            a(new gv0.d(this, nhVar, i16, ml4Var));
        } else {
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new a1(nhVar, i16, ml4Var.f405007e));
        }
    }

    public int h(int i16) {
        boolean z16 = !rg0.m.s() && rg0.j1.a();
        Boolean boolValueOf = Boolean.valueOf(z16);
        Integer numValueOf = Integer.valueOf(i16);
        boolean z17 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "triggerSync checkUse:%s scene:%s [%s]", boolValueOf, numValueOf, new c4());
        if (z16) {
            gv0.c cVar = new gv0.c(this, i16, 7, false, com.tencent.mm.booter.w1.e());
            a(cVar);
            return cVar.hashCode();
        }
        a1 a1Var = new a1(i16);
        rg0.j1.n().f345592b.g(a1Var);
        return a1Var.hashCode();
    }

    public final synchronized void i() {
        WakerLock wakerLock = this.f216309g;
        if (wakerLock != null && wakerLock.isLocking()) {
            this.f216309g.unLock();
            return;
        }
        Object[] objArr = new Object[2];
        WakerLock wakerLock2 = this.f216309g;
        objArr[0] = wakerLock2 == null ? "null" : Boolean.valueOf(wakerLock2.isLocking());
        objArr[1] = Boolean.valueOf(vs4.c.f385905a);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SyncService", "wakeUnlock syncWakerLock locking?:%s foreground:%s", objArr);
    }
}
