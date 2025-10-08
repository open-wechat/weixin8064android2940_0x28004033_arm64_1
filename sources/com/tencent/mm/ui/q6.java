package com.tencent.mm.ui;

import java.io.IOException;

/* loaded from: classes9.dex */
public class q6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f196381d;

    /* renamed from: e */
    public final /* synthetic */ u6 f196382e;

    public q6(u6 u6Var, com.tencent.mm.vfs.r6 r6Var) {
        this.f196382e = u6Var;
        this.f196381d = r6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "storageDisableAlertExpt on", null);
        com.tencent.mm.vfs.r6 r6Var = this.f196381d;
        if (!r6Var.m()) {
            try {
                r6Var.k();
            } catch (IOException unused) {
            }
        }
        boolean z16 = ht4.b1.f264818a;
        boolean z17 = ht4.b1.f264819b;
        u6 u6Var = this.f196382e;
        if (z17) {
            ql3.f.INSTANCE.c(25984, 400, "", "", "");
            ht4.b1.f264820c = true;
            eo.q0.f222342a.e(u6Var.f197705d.f195460a);
            return;
        }
        eo.q0 q0Var = eo.q0.f222342a;
        long jA = q0Var.a();
        eo.p0 p0VarB = q0Var.b(jA);
        if (p0VarB == eo.p0.f222338e) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f7 f7Var = u6Var.f197705d;
            if (jCurrentTimeMillis - f7Var.f195470k > 10800000) {
                long jA2 = f7.a(f7Var);
                u6Var.f197705d.f195470k = System.currentTimeMillis();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "auto clean cache first, sizeCleaned = " + jA2, null);
                ql3.f.INSTANCE.c(25984, 300, "", "", "", Long.valueOf(jA2));
                return;
            }
            return;
        }
        eo.p0 p0Var = eo.p0.f222339f;
        if (p0VarB == p0Var || jo.l.b(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            long jA3 = f7.a(u6Var.f197705d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "will show alert, auto clean cache first, sizeCleaned = " + jA3, null);
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.c(25984, 301, "", "", "", Long.valueOf(jA3));
            if (jA3 < 0 || q0Var.b(jA + jA3) == p0Var || jo.l.b(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                q0Var.e(u6Var.f197705d.f195460a);
            } else {
                fVar.c(25984, 302, "", "", "", Long.valueOf(jA3));
            }
        }
    }
}
