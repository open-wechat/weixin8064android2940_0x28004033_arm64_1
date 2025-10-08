package com.tencent.mm.plugin.appbrand.media.record;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class i0 implements l {

    /* renamed from: a */
    public k f80876a;

    /* renamed from: b */
    public AudioRecordVoIPInterruptListener$CheckInterruptTask f80877b;

    /* renamed from: c */
    public AudioRecordVoIPInterruptListener$StartInterruptEventListenTask f80878c;

    /* renamed from: d */
    public AudioRecordVoIPInterruptListener$StopInterruptEventListenTask f80879d;

    /* renamed from: e */
    public boolean f80880e = false;

    public boolean a() {
        k kVar = this.f80876a;
        if (kVar == null) {
            m2.e("MicroMsg.Record.AudioRecordVoIPInterruptListener", "callback is invalid", null);
            return false;
        }
        if (this.f80877b == null) {
            this.f80877b = new AudioRecordVoIPInterruptListener$CheckInterruptTask(kVar);
        }
        this.f80877b.e();
        m2.j("MicroMsg.Record.AudioRecordVoIPInterruptListener", "isInterrupted:%b", Boolean.valueOf(this.f80877b.f80834f));
        return this.f80877b.f80834f;
    }

    public void b() {
        k kVar = this.f80876a;
        if (kVar == null) {
            m2.e("MicroMsg.Record.AudioRecordVoIPInterruptListener", "callback is invalid", null);
            return;
        }
        if (this.f80878c == null) {
            this.f80878c = new AudioRecordVoIPInterruptListener$StartInterruptEventListenTask(kVar);
        }
        this.f80880e = true;
        this.f80878c.d();
    }
}
