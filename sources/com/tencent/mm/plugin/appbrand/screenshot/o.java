package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f83398d;

    public o(q qVar) {
        this.f83398d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppBrandScreenshotInfo.CREATOR.getClass();
        long jA = fp.d.a() - 2592000000L;
        q qVar = this.f83398d;
        qVar.getClass();
        lt4.i0 i0Var = gl.e0.f249059q;
        i0Var.getClass();
        lt4.h0 h0VarX = gl.e0.f249061s.x(Long.valueOf(jA));
        if (i0Var instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var.c();
        lt4.e eVar = (lt4.e) h0VarX;
        String strC = eVar.c();
        String[] strArrE = eVar.e();
        kotlin.jvm.internal.o.g(table, "table");
        String str = "";
        StringBuilder sb6 = new StringBuilder("deleteLastModifiedEarlierThan, sql: ");
        if (strC != null) {
            if ((wk5.n0.K(strC) ^ true ? strC : null) != null) {
                String str2 = " WHERE " + strC;
                if (str2 != null) {
                    str = str2;
                }
            }
        }
        sb6.append("DELETE FROM " + table + str);
        sb6.append(", timeMs: ");
        sb6.append(jA);
        m2.j("MicroMsg.AppBrandScreenshotInfoStorage", sb6.toString(), null);
        ht4.i0 i0Var2 = qVar.f83407d;
        m2.j("MicroMsg.AppBrandScreenshotInfoStorage", "deleteAllExpired, deleteCount: " + (i0Var2 != null ? i0Var2.delete(table, strC, strArrE) : -1), null);
    }
}
