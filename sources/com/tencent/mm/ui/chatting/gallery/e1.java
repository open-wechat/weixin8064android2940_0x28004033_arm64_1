package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f188874d;

    /* renamed from: e */
    public final /* synthetic */ Boolean f188875e;

    /* renamed from: f */
    public final /* synthetic */ n0 f188876f;

    /* renamed from: g */
    public final /* synthetic */ g1 f188877g;

    public e1(g1 g1Var, long j16, Boolean bool, n0 n0Var) {
        this.f188877g = g1Var;
        this.f188874d = j16;
        this.f188875e = bool;
        this.f188876f = n0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f188874d;
        g1 g1Var = this.f188877g;
        g1Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "isBizChat = " + n0.C, null);
        boolean z16 = n0.C;
        String str = g1Var.f188929a;
        if (z16) {
            g1Var.f188936h = nt0.n8.b().k().k(str, n0.B);
        } else {
            g1Var.f188936h = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).s4(str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "<init>, totalCount = " + g1Var.f188936h, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "totalCount spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (n0.C) {
            g1Var.f188937i = nt0.n8.b().k().l(g1Var.f188929a, n0.B, j16);
        } else {
            g1Var.f188937i = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).t4(str, j16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "min spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
        if (System.currentTimeMillis() - jCurrentTimeMillis2 > 1000) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AutoList", "explain : %s", ((com.tencent.mm.storage.k8) nt0.n8.b().v()).d1(str, j16));
        }
        g1Var.f188938j = g1Var.f188937i;
        g1Var.f188935g = true;
        if (this.f188875e.booleanValue() || g1Var.f188934f) {
            g1Var.f188942n.postDelayed(new d1(this), 0L);
        }
    }
}
