package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes10.dex */
public final class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r1 f181392d;

    public q1(r1 r1Var) {
        this.f181392d = r1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        r1 r1Var = this.f181392d;
        boolean z16 = r1Var.f181416h;
        if (z16) {
            r1.d(r1Var);
        } else {
            r1Var.f181416h = true;
            while (true) {
                if (r1Var.f181414f.size() >= 10) {
                    break;
                }
                if (r1.d(r1Var) <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "has no data to load\uff0cchatting init sync end:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                    break;
                }
            }
        }
        ah0.v.V(new p1(r1Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "[isInit:" + z16 + "] fav load data end:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", startIndex:" + r1Var.f181417i, null);
    }
}
