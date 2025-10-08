package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public final class n0 implements com.tencent.mm.app.p2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f141245d;

    public n0(s0 s0Var) {
        this.f141245d = s0Var;
    }

    @Override // com.tencent.mm.app.p2
    public final void b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkCameraManager", "onScreen: " + z16, null);
        this.f141245d.f141321r = z16 ^ true;
    }
}
