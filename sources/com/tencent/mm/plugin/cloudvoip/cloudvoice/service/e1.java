package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f90456d;

    /* renamed from: e */
    public final /* synthetic */ f1 f90457e;

    public e1(f1 f1Var, ArrayList arrayList) {
        this.f90457e = f1Var;
        this.f90456d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        o2 o2Var = this.f90457e.f90462a;
        if (o2Var.f90570n != n2.InRoom) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceService", "hy: onSpeakerListChanged but not in room!", null);
            return;
        }
        b bVar = o2Var.C;
        if (bVar != null) {
            bVar.a(0, 0, "on talklist change", this.f90456d);
        }
    }
}
