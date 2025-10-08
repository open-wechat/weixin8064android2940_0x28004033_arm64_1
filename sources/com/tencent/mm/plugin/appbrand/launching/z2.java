package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class z2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f80557d;

    public z2(x2 x2Var) {
        this.f80557d = x2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            x2 x2Var = this.f80557d;
            x2Var.h(x2Var.a());
            com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f80557d.f80462r, KSProcessWeAppLaunch.stepPrepareResourceProcess);
        } catch (Throwable th6) {
            try {
                com.tencent.mm.plugin.appbrand.keylogger.w.c(this.f80557d.f80462r, KSProcessWeAppLaunch.stepPrepareResourceProcess, th6.getLocalizedMessage());
                this.f80557d.l(56);
                if (th6 instanceof bc) {
                    x2 x2Var2 = this.f80557d;
                    x2Var2.f80469u1 = true;
                    i3 i3Var = x2Var2.f80451h;
                    Object[] objArr = new Object[3];
                    objArr[0] = x2Var2.f80460q;
                    objArr[1] = x2Var2.f80462r;
                    objArr[2] = Boolean.valueOf(i3Var == null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "notifyRestartOnLaunchRequested username[%s] appId[%s] null==callback[%b]", objArr);
                    if (i3Var != null) {
                        ((j1) i3Var).q();
                    }
                } else if (th6 instanceof cc) {
                    this.f80557d.b("RestartOtherAppErrorOnMigrateRequested", new h3() { // from class: com.tencent.mm.plugin.appbrand.launching.z2$$a
                        @Override // com.tencent.mm.plugin.appbrand.launching.h3
                        public final boolean a() {
                            z2 z2Var = this.f80558a;
                            Throwable th7 = th6;
                            ((j1) z2Var.f80557d.f80451h).a(((cc) th7).f79666d);
                            return true;
                        }
                    });
                } else {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", th6, "call() exp ", new Object[0]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    eb.a(R.string.f46164nf, this.f80557d);
                    this.f80557d.h(x2.f80445z1);
                }
                ICommLibReader iCommLibReader = this.f80557d.f80478z;
                if (iCommLibReader == null) {
                }
            } finally {
                ICommLibReader iCommLibReader2 = this.f80557d.f80478z;
                if (iCommLibReader2 != null) {
                    wm5.d.a(iCommLibReader2);
                }
            }
        }
    }
}
