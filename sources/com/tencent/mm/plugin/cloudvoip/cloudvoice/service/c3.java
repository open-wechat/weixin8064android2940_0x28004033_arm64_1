package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class c3 implements vw.i {

    /* renamed from: a */
    public vw.h f90449a;

    /* renamed from: b */
    public OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask f90450b;

    /* renamed from: c */
    public OpenVoiceVoIPInterruptListener$StopInterruptEventListenTask f90451c;

    /* renamed from: d */
    public boolean f90452d = false;

    public void a() {
        vw.h hVar = this.f90449a;
        if (hVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceVoIPInterruptListener", "callback is invalid", null);
            return;
        }
        if (this.f90450b == null) {
            this.f90450b = new OpenVoiceVoIPInterruptListener$StartInterruptEventListenTask(hVar);
        }
        this.f90452d = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVoIPInterruptListener", "startListenInterruptEvent", null);
        this.f90450b.d();
    }

    public void b() {
        if (!this.f90452d) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceVoIPInterruptListener", "not start listen", null);
            return;
        }
        this.f90452d = false;
        if (this.f90451c == null) {
            this.f90451c = new OpenVoiceVoIPInterruptListener$StopInterruptEventListenTask();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVoIPInterruptListener", "stopListenInterruptEvent", null);
        this.f90451c.e();
    }
}
