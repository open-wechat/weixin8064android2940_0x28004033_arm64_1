package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes7.dex */
public class h5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j5 f178689d;

    public h5(j5 j5Var) {
        this.f178689d = j5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        j5 j5Var = this.f178689d;
        long j16 = jCurrentTimeMillis - j5Var.f178714p;
        boolean z16 = j5Var.f178712n;
        boolean z17 = j5Var.f178711m;
        boolean z18 = j5Var.f178710i;
        if (z16) {
            if (j16 < 10800000) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SceneAppMsg", "summerbig ERR: Try Run service runningFlag:" + j5Var.f178712n + " timeWait:" + j16 + ">=MAX_TIME_WAIT sending:" + j5Var.f178711m + " recving:" + j5Var.f178710i, null);
        }
        j5Var.f178712n = true;
        j5Var.f178711m = false;
        j5Var.f178713o = 4;
        j5Var.f178710i = false;
        j5Var.f178715q.b();
        j5Var.f178716r.c(10L, 10L);
    }

    public String toString() {
        return super.toString() + "|run";
    }
}
