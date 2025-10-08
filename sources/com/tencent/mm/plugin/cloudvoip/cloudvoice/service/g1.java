package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vw.g f90471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f90472e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2 f90473f;

    public g1(o2 o2Var, vw.g gVar, b bVar) {
        this.f90473f = o2Var;
        this.f90471d = gVar;
        this.f90472e = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o2 o2Var = this.f90473f;
        int iK = o2Var.k(this.f90471d);
        b bVar = this.f90472e;
        if (iK == -9999) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceService", "hy: pending exit. waiting for next time", null);
            o2Var.W = bVar;
        } else if (bVar != null) {
            if (iK == 0) {
                bVar.a(0, 0, "", "");
            } else {
                bVar.a(-10086, -17, "exit failed", "");
            }
        }
    }
}
