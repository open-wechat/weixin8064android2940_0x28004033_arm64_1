package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class e4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h4 f194756d;

    public e4(h4 h4Var) {
        this.f194756d = h4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zA = rg0.j1.a();
        h4 h4Var = this.f194756d;
        if (!zA) {
            h4Var.C.d();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnterpriseConversationAdapter", "dkpno handleDataChange acc has not ready", null);
            return;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        h4Var.f();
        long jCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) * 3;
        int i16 = h4.E;
        boolean z17 = h4Var.B;
        long j16 = (jCurrentTimeMillis2 + h4.D) / 2;
        h4.D = j16;
        h4Var.B = false;
        h4Var.C.c(j16, j16);
    }
}
