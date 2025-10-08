package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f90446d;

    /* renamed from: e */
    public final /* synthetic */ d1 f90447e;

    public c1(d1 d1Var, int i16) {
        this.f90447e = d1Var;
        this.f90446d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        d1 d1Var = this.f90447e;
        o2 o2Var = d1Var.f90454a;
        boolean z16 = o2Var.Q;
        int i16 = this.f90446d;
        if (z16) {
            o2Var.h();
            o2 o2Var2 = d1Var.f90454a;
            b bVar = o2Var2.B1;
            if (bVar != null) {
                o2Var2.c(bVar, -10086, -6, "join room failed, now is callend: " + i16);
            }
        }
        o2 o2Var3 = d1Var.f90454a;
        if (o2Var3.f90570n != n2.InRoom) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceService", "hy: current not in room", null);
            o2 o2Var4 = d1Var.f90454a;
            o2Var4.X = -1L;
            o2Var4.i();
            return;
        }
        b bVar2 = o2Var3.A;
        if (bVar2 != null) {
            bVar2.a(-10087, i16, "call end", o2Var3.f90571o);
        }
        o2 o2Var5 = d1Var.f90454a;
        o2Var5.X = -1L;
        o2Var5.f90570n = n2.NotInRoom;
        o2Var5.i();
    }
}
