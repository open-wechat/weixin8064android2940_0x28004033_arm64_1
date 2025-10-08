package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes8.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f90601d;

    public p0(r0 r0Var) {
        this.f90601d = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r0 r0Var = this.f90601d;
        i iVar = r0Var.f90639a.f90482b.L1;
        if (iVar != null) {
            i61.k kVar = (i61.k) iVar;
            kVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "qlong: dispatchInterruptionBegin by onPhoneCall!", null);
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) kVar.f267229a.get();
            if (c0Var != null) {
                com.tencent.mm.plugin.appbrand.jsapi.audio.f.a(c0Var);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: hy: phone broken. exit room if in room", null);
        r0Var.f90639a.f90482b.k(vw.g.ReasonInCommingCall);
    }
}
