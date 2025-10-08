package ut;

import java.util.HashSet;
import java.util.Iterator;
import java.util.PriorityQueue;

@cv4.b
/* loaded from: classes7.dex */
public final class o1 extends bv4.w implements tt.z {

    /* renamed from: d */
    public final PriorityQueue f375510d = new PriorityQueue(20, l1.f375497d);

    /* renamed from: e */
    public final HashSet f375511e = new HashSet();

    /* renamed from: f */
    public boolean f375512f;

    public final synchronized void aa(tt.d0 d0Var) {
        tt.d0 d0Var2;
        Object objPeek;
        synchronized (this.f375510d) {
            d0Var2 = (tt.d0) this.f375510d.peek();
            this.f375510d.offer(d0Var);
            objPeek = this.f375510d.peek();
            kotlin.jvm.internal.o.d(objPeek);
        }
        tt.d0 d0Var3 = (tt.d0) objPeek;
        tt.f0 f0Var = d0Var3.f366882c;
        boolean z16 = f0Var == tt.f0.f366892i || f0Var == tt.f0.f366894n;
        this.f375512f = z16 ? false : true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamBackup.TaskStatusService", "doStatusNotify, newTop=" + d0Var3 + ", oldTop=" + d0Var2 + ", showProgress=" + z16, null);
        Iterator it = this.f375511e.iterator();
        while (it.hasNext()) {
            ((tt.y) it.next()).a(d0Var3);
        }
    }

    public synchronized long da() {
        tt.d0 d0Var;
        synchronized (this.f375510d) {
            d0Var = (tt.d0) this.f375510d.peek();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamBackup.TaskStatusService", "[getIntentByInfo] topInfo=" + d0Var, null);
        if (d0Var == null) {
            return -1L;
        }
        return d0Var.f366880a;
    }

    public final void fa(long j16, String transferStats, int i16) {
        boolean z16;
        Object next;
        tt.d0 d0Var;
        kotlin.jvm.internal.o.g(transferStats, "transferStats");
        synchronized (this.f375510d) {
            Iterator it = this.f375510d.iterator();
            while (true) {
                z16 = true;
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((tt.d0) next).f366880a == j16) {
                        break;
                    }
                }
            }
            tt.d0 d0Var2 = (tt.d0) next;
            if (d0Var2 == null) {
                return;
            }
            tt.f0 f0Var = d0Var2.f366882c;
            if (f0Var != tt.f0.f366892i && f0Var != tt.f0.f366894n) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RoamBackup.TaskStatusService", "Denied to update progress for info=" + d0Var2, null);
                return;
            }
            d0Var2.f366884e = i16;
            if (this.f375512f) {
                transferStats = "";
            }
            d0Var2.f366885f = transferStats;
            synchronized (this) {
                synchronized (this.f375510d) {
                    d0Var = (tt.d0) this.f375510d.peek();
                }
                if (d0Var == null || d0Var.f366880a != j16) {
                    z16 = false;
                }
                if (z16) {
                    Iterator it5 = this.f375511e.iterator();
                    while (it5.hasNext()) {
                        ((tt.y) it5.next()).a(d0Var);
                    }
                }
            }
        }
    }

    public final void ga(long j16, tt.h0 taskType, tt.f0 status, String summary) {
        tt.d0 d0Var;
        kotlin.jvm.internal.o.g(taskType, "taskType");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(summary, "summary");
        if (status == tt.f0.f366889f) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RoamBackup.TaskStatusService", "use removeStateByPkgId() instead push NORMAL info. pkgId=" + j16, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamBackup.TaskStatusService", "setSettingsDisplay, " + j16 + ", " + taskType + ", " + status + ", " + summary, null);
        synchronized (this.f375510d) {
            tt.d0 d0Var2 = (tt.d0) yg1.f.a(this.f375510d, new m1(j16));
            d0Var = new tt.d0(j16, taskType, status, summary, (k1.f375496a[status.ordinal()] == 1 || d0Var2 == null) ? 0 : d0Var2.f366884e, "", System.currentTimeMillis());
        }
        aa(d0Var);
    }

    public synchronized void ma(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamBackup.TaskStatusService", "Remove state by packageId=" + j16, null);
        synchronized (this.f375510d) {
            if (((tt.d0) yg1.f.a(this.f375510d, new n1(j16))) == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamBackup.TaskStatusService", "Fail to find info by pkgId=" + j16, null);
                return;
            }
            tt.d0 d0Var = (tt.d0) this.f375510d.poll();
            if (d0Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamBackup.TaskStatusService", "Remove state by packageId=" + j16 + ", topInfo=" + d0Var, null);
                aa(d0Var);
            } else {
                tt.d0 d0Var2 = new tt.d0(j16, tt.h0.f366902g, tt.f0.f366889f, "", 0, "", 0L);
                Iterator it = this.f375511e.iterator();
                while (it.hasNext()) {
                    ((tt.y) it.next()).a(d0Var2);
                }
            }
        }
    }
}
