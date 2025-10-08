package com.tencent.mm.ui;

import com.tencent.mm.hardcoder.WXHardCoderJNI;

/* loaded from: classes9.dex */
public class b8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public long f185619d = 2000;

    public b8(LauncherUI launcherUI) {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "resumeLogoutJump logoutExitCheck tid[%d]", Long.valueOf(Thread.currentThread().getId()));
        com.tencent.mm.sdk.platformtools.x3.l(this);
        if (nt0.n8.h()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "resumeLogoutJump logoutExitCheck done uin[%d]", Integer.valueOf(rg0.j1.b().h()));
            return;
        }
        boolean z16 = com.tencent.mm.app.x.INSTANCE.f51246n;
        if (z16 || vs4.c.f385905a) {
            long j16 = this.f185619d + 2000;
            this.f185619d = j16;
            if (j16 > 10000) {
                this.f185619d = 2000L;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "resumeLogoutJump logoutExitCheck isAppOnForeground[%b] foreground[%b] trigger next [%d]", Boolean.valueOf(z16), Boolean.valueOf(vs4.c.f385905a), Long.valueOf(this.f185619d));
            com.tencent.mm.sdk.platformtools.x3.i(this, this.f185619d);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "resumeLogoutJump terminateApp logoutExitCheck logout and background kill exit!!!", null);
        if (WXHardCoderJNI.getInstance().isCheckEnv()) {
            ((rd5.t0) rd5.t0.f344539d).h(new a8(this), "terminateApp");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI", "resumeLogoutJump terminateApp logoutExitCheck logout and background kill exit app done", null);
    }
}
