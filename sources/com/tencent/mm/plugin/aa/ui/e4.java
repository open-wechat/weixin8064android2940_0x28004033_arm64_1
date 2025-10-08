package com.tencent.mm.plugin.aa.ui;

/* loaded from: classes7.dex */
public class e4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f68433d;

    /* renamed from: e */
    public final /* synthetic */ String f68434e;

    /* renamed from: f */
    public final /* synthetic */ g4 f68435f;

    public e4(g4 g4Var, String str, String str2) {
        this.f68435f = g4Var;
        this.f68433d = str;
        this.f68434e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        g4 g4Var = this.f68435f;
        if (com.tencent.mm.vfs.w6.k(g4Var.f68471e.a7())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", " upload success , delete file", null);
            com.tencent.mm.vfs.w6.h(g4Var.f68471e.a7());
        }
        LaunchAAUI launchAAUI = g4Var.f68471e;
        if (launchAAUI.f68324m != 4) {
            launchAAUI.l7(g4Var.f68467a, g4Var.f68468b, this.f68433d, this.f68434e, g4Var.f68469c, g4Var.f68470d);
        } else if (!launchAAUI.i7()) {
            g4Var.f68471e.m7(g4Var.f68467a, g4Var.f68468b, this.f68433d, this.f68434e, g4Var.f68469c, g4Var.f68470d);
        } else {
            LaunchAAUI launchAAUI2 = g4Var.f68471e;
            launchAAUI2.m7(g4Var.f68467a, g4Var.f68468b, this.f68433d, this.f68434e, g4Var.f68469c, launchAAUI2.A1);
        }
    }
}
