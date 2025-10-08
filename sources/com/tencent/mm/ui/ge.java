package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class ge implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd f195535d;

    public ge(yd ydVar) {
        this.f195535d = ydVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iQ1;
        if (rg0.j1.a()) {
            iQ1 = com.tencent.mm.sdk.platformtools.x8.q1((Integer) nt0.n8.b().q().l(143618, null));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.UnreadCountHelper", "getAddrTabUnreadCount, but mmcore not ready", null);
            iQ1 = 0;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new fe(this, iQ1));
    }
}
