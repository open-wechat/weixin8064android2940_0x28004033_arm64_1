package com.tencent.mm.modelimage;

/* loaded from: classes7.dex */
public class s0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r0 f67072d;

    public s0(r0 r0Var) {
        this.f67072d = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        r0 r0Var = this.f67072d;
        long j16 = jCurrentTimeMillis - r0Var.f67043i;
        if (r0Var.f67041g) {
            if (j16 < 60000) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgService", "ERR: Try Run service runningFlag:" + r0Var.f67041g + " timeWait:" + j16 + ">=MAX_TIME_WAIT sending:" + r0Var.f67041g, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgService", "run from run", null);
        r0Var.f67041g = true;
        r0Var.f67042h = 3;
        r0Var.f67045n.b();
        r0Var.f67046o.c(10L, 10L);
    }

    public String toString() {
        return super.toString() + "|run";
    }
}
