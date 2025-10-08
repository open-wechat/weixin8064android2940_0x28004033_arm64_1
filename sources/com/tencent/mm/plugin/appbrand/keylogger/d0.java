package com.tencent.mm.plugin.appbrand.keylogger;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public class d0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        r6[] r6VarArrE;
        String strC = f0.c();
        if (x8.K0(strC)) {
            m2.s("MicroMsg.DefaultKeyStepLogger", "doCleanJob getKeyStepRootDir null", null);
        } else {
            long jE = f0.e(f0.f79281a.format(Long.valueOf(System.currentTimeMillis() - 604800000)));
            m2.j("MicroMsg.DefaultKeyStepLogger", "doCleanJob rootDir:%s expiredDateTime:%d", strC, Long.valueOf(jE));
            r6 r6Var = new r6(strC);
            if (r6Var.w()) {
                r6[] r6VarArrE2 = r6Var.E();
                if (r6VarArrE2 == null || r6VarArrE2.length == 0) {
                    m2.j("MicroMsg.DefaultKeyStepLogger", "doCleanJob no dirs", null);
                } else {
                    for (int i16 = 0; i16 < r6VarArrE2.length; i16++) {
                        if (r6VarArrE2[i16].w()) {
                            long jE2 = f0.e(r6VarArrE2[i16].getName());
                            m2.j("MicroMsg.DefaultKeyStepLogger", "dateTimeOfDir:%d", Long.valueOf(jE2));
                            if (jE2 <= jE) {
                                m2.j("MicroMsg.DefaultKeyStepLogger", "doCleanJob expired dirPath:%s", r6VarArrE2[i16].t());
                                r6 r6Var2 = r6VarArrE2[i16];
                                if (r6Var2 != null && r6Var2.m() && r6Var2.w() && (r6VarArrE = r6Var2.E()) != null) {
                                    for (r6 r6Var3 : r6VarArrE) {
                                        r6Var3.l();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        a3.d().edit().putLong("MMTempKeyStepLogger-Last-Clean-Time", System.currentTimeMillis()).commit();
    }
}
