package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f90488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f90489e;

    public j2(k2 k2Var, int i16) {
        this.f90489e = k2Var;
        this.f90488d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "mJoinFailed->join fail, reset session", null);
        k2 k2Var = this.f90489e;
        o2 o2Var = k2Var.f90496b;
        o2Var.f90562d.c(o2Var.f90572p);
        k2Var.f90496b.h();
        k2Var.f90496b.c(k2Var.f90495a, -10086, -5, "join room callback failed: " + this.f90488d);
    }
}
