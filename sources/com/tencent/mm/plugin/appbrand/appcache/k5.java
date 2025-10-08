package com.tencent.mm.plugin.appbrand.appcache;

import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public abstract class k5 {
    public static String a(h8 h8Var, String str) {
        if (h8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        h8Var.a();
        InputStream inputStreamC = h8Var.c(str);
        if (inputStreamC == null) {
            return null;
        }
        try {
            inputStreamC.mark(inputStreamC.available());
            String strC = rj.k.c(inputStreamC, 4096);
            inputStreamC.reset();
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(h8Var.b() + "_xdir/" + str);
            com.tencent.mm.vfs.r6 r6VarR = r6Var.r();
            if (r6VarR.m() && r6VarR.x()) {
                r6VarR.l();
            }
            r6VarR.H();
            if (!strC.equals(com.tencent.mm.vfs.w6.q(r6Var.t()))) {
                if (r6Var.w()) {
                    Runtime.getRuntime().exec("rm -r " + r6Var.o());
                } else {
                    r6Var.l();
                }
                OutputStream outputStreamI = com.tencent.mm.vfs.w6.I(r6Var);
                rj.f.a(inputStreamC, outputStreamI);
                com.tencent.mm.sdk.platformtools.x8.v1(outputStreamI);
            }
            return r6Var.o();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.PkgPartialCopy", e16, "copy failed", new Object[0]);
            return null;
        } finally {
            com.tencent.mm.sdk.platformtools.x8.v1(inputStreamC);
        }
    }
}
