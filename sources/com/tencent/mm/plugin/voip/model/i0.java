package com.tencent.mm.plugin.voip.model;

import gl.jb;

/* loaded from: classes13.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f166540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f166541e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f166542f;

    public i0(long j16, long j17, int i16) {
        this.f166540d = j16;
        this.f166541e = j17;
        this.f166542f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("markCgiCalled() executed with: roomId = ");
        long j16 = this.f166540d;
        sb6.append(j16);
        sb6.append(", roomKey = ");
        long j17 = this.f166541e;
        sb6.append(j17);
        sb6.append(", inviteId = ");
        int i16 = this.f166542f;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", sb6.toString(), null);
        if (j16 == 0 && i16 > 0) {
            j0 j0Var = j0.f166632a;
            jb jbVarI = j0Var.i(jb.Z0(i16));
            if (jbVarI != null) {
                if (jbVarI.V0() == 0 && j16 != 0) {
                    jbVarI.C1(j16);
                    jbVarI.G1(j17);
                }
                jbVarI.d1(1);
                j0Var.u(jbVarI);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "markCgiCalled: update state by invite id", null);
                return;
            }
            return;
        }
        if (j16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPBubbleHelper", "markCgiCalled: get bubble info from db error", null);
            return;
        }
        j0 j0Var2 = j0.f166632a;
        jb jbVar = (jb) jb.c1(j16).o(dd4.b.f210292n.a().L2(), jb.class);
        if (jbVar != null) {
            if (!(jbVar.W0() == j17)) {
                jbVar = null;
            }
            if (jbVar != null) {
                jbVar.d1(1);
                j0.f166632a.u(jbVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "markCgiCalled: update state", null);
            }
        }
    }
}
