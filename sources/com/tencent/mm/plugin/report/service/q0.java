package com.tencent.mm.plugin.report.service;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes4.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.q0 f148971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f148972e;

    public q0(r0 r0Var, wq4.q0 q0Var) {
        this.f148972e = r0Var;
        this.f148971d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        wq4.q0 q0Var = this.f148971d;
        r0 r0Var = this.f148972e;
        try {
            r0Var.f148973d.f148851p = System.currentTimeMillis();
            r2 r2VarD = j1.u().d();
            r2VarD.x(y2.USERINFO_CLOG_SAMPLING_REFRESH_TIME_LONG, Long.valueOf(r0Var.f148973d.f148851p));
            r2VarD.i(false);
            g0 g0Var = r0Var.f148973d;
            int i16 = g0Var.f148849n;
            int i17 = q0Var.f407848d;
            if (i16 == i17 && g0Var.f148850o == q0Var.f407851g) {
                m2.j("MicroMsg.cLog", "Version not changed, use previous settings (%d / %d)", Integer.valueOf(i17), Integer.valueOf(q0Var.f407851g));
            } else {
                w6.S(r6.j(a3.f181960a.getFileStreamPath("clog-settings")).t(), q0Var.toByteArray());
                g0.r(r0Var.f148973d);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.cLog", e16, "Failed to parse response.", new Object[0]);
        }
    }
}
