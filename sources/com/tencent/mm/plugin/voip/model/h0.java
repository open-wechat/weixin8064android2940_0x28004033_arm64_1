package com.tencent.mm.plugin.voip.model;

import gl.jb;

/* loaded from: classes13.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f166506d = new h0();

    public static final void a(jb jbVar) {
        if (!j0.d()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPBubbleHelper", "shutDownNetScene: switch not enable, skip cgi call", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "shutDownNetScene: " + jbVar.V0() + ' ' + jbVar.J0() + ' ' + jbVar.G0(), null);
        new ed4.u((int) jbVar.V0(), jbVar.W0(), "", 8, (int) (System.currentTimeMillis() - jbVar.I0()), jbVar.F0() == 0 ? 0 : (int) (((jbVar.D0() > 0 ? jbVar.D0() : System.currentTimeMillis()) - jbVar.F0()) / 1000)).O();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.h0.run():void");
    }
}
