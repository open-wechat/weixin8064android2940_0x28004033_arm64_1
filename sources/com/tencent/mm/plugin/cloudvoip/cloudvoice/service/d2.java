package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f90455d;

    public d2(e2 e2Var) {
        this.f90455d = e2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e2 e2Var = this.f90455d;
        if (x8.K0(e2Var.f90458a.f90572p)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceService", "hy: not in room now", null);
            return;
        }
        o2 o2Var = e2Var.f90458a;
        o2Var.f90562d.c(o2Var.f90572p);
        o2 o2Var2 = e2Var.f90458a;
        o2Var2.f90562d.b(o2Var2.f90572p, o2Var2.f90577r, new c2(this));
    }
}
