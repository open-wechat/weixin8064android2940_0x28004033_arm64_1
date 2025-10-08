package com.tencent.mm.ui.chatting.component;

import android.os.SystemClock;

/* loaded from: classes7.dex */
public class z5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f188397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f188398e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f188399f;

    public z5(d6 d6Var, int i16, String str, int i17) {
        this.f188397d = i16;
        this.f188398e = str;
        this.f188399f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f188398e;
        int i16 = this.f188397d;
        int iAa = i16 == 2 ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str) : 0;
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(str);
        int iG1 = p3VarP == null ? 0 : p3VarP.g1();
        com.tencent.mm.booter.g3 g3Var = com.tencent.mm.booter.g3.f60464q;
        if (g3Var.f60475k == null) {
            g3Var.f60475k = nt0.w1.s();
        }
        if (g3Var.f60475k.equals(str)) {
            return;
        }
        com.tencent.mm.booter.f3 f3Var = g3Var.f60469e;
        if (f3Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StayTimeReport", "enterChattingUI, not close:%s", f3Var.f60449a);
            g3Var.a(g3Var.f60469e.f60449a);
        }
        com.tencent.mm.storage.n2 n2Var = g3Var.f60465a;
        if (n2Var.c(6, 0) == 0) {
            n2Var.h(4, com.tencent.mm.sdk.platformtools.x8.i1());
        }
        g3Var.f60466b.alive();
        g3Var.f60467c.alive();
        g3Var.f60468d.alive();
        com.tencent.mm.booter.f3 f3Var2 = new com.tencent.mm.booter.f3(g3Var);
        g3Var.f60469e = f3Var2;
        f3Var2.f60457i = g3Var.f60470f;
        g3Var.f60470f = 0;
        f3Var2.f60449a = str;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        g3Var.f60473i = SystemClock.elapsedRealtime();
        com.tencent.mm.booter.f3 f3Var3 = g3Var.f60469e;
        f3Var3.f60450b = i16;
        int i17 = this.f188399f;
        f3Var3.f60452d = i17;
        f3Var3.f60453e = iG1;
        f3Var3.f60454f = iAa;
        f3Var3.f60455g = com.tencent.mm.sdk.platformtools.x8.i1();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StayTimeReport", "enter chattingUI: chatUser:%s----type:%d, notifyOpen:%d, unreadCount:%d, membercount:%d", str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(iG1), Integer.valueOf(iAa));
    }
}
