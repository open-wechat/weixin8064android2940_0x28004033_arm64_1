package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes8.dex */
public class x1 implements vw.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f90694a;

    public x1(o2 o2Var) {
        this.f90694a = o2Var;
    }

    @Override // vw.h
    public void a() {
        o2 o2Var = this.f90694a;
        if (o2Var.N1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "is interrupting", null);
            return;
        }
        o2Var.N1 = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "onInterruptionBegin", null);
        o2Var.l(new w1(o2Var));
    }

    @Override // vw.h
    public void b() {
        o2 o2Var = this.f90694a;
        if (!o2Var.N1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "not call onInterruptionEnd", null);
        } else {
            o2Var.N1 = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "onInterruptionEnd", null);
        }
    }
}
