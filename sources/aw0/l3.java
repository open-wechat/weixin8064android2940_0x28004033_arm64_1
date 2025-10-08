package aw0;

import java.util.HashMap;

/* loaded from: classes7.dex */
public class l3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f9811d;

    public l3(n3 n3Var) {
        this.f9811d = n3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        n3 n3Var = this.f9811d;
        long j16 = jCurrentTimeMillis - n3Var.f9844t;
        boolean z16 = n3Var.f9842r;
        boolean z17 = n3Var.f9841q;
        boolean z18 = n3Var.f9840p;
        if (z16) {
            if (j16 < 3600000) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoService", "ERR: Try Run service runningFlag:" + n3Var.f9842r + " timeWait:" + j16 + ">=MAX_TIME_WAIT sending:" + n3Var.f9841q + " recving:" + n3Var.f9840p, null);
            if (((HashMap) n3Var.f9839o).size() != 0 && n3Var.f9841q && j16 < 3600000) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoService", "already sending, do not reset service", null);
                return;
            }
        }
        n3Var.f9843s = 3;
        n3Var.f9842r = true;
        n3Var.f9841q = false;
        n3Var.f9840p = false;
        n3Var.f9846v = null;
        n3Var.f9845u = null;
        n3Var.f9847w.b();
        n3Var.f9833f.c(10L, 10L);
    }

    public String toString() {
        return super.toString() + "|run";
    }
}
