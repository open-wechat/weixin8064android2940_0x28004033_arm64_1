package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f194859d;

    public i2(o2 o2Var) {
        this.f194859d = o2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zA = rg0.j1.a();
        o2 o2Var = this.f194859d;
        if (!zA) {
            o2Var.G.d();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationAdapter", "dkpno handleDataChange acc has not ready", null);
            return;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        o2Var.f();
        long jCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) * 3;
        int i16 = o2.I;
        boolean z17 = o2Var.F;
        long j16 = (jCurrentTimeMillis2 + o2.H) / 2;
        o2.H = j16;
        o2Var.F = false;
        o2Var.G.c(j16, j16);
    }
}
