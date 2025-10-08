package com.tencent.mm.plugin.report.service;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes4.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f148953d;

    public k0(g0 g0Var) {
        this.f148953d = g0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0 g0Var = this.f148953d;
        g0Var.getClass();
        m2.j("MicroMsg.cLog", "Update CLog ratio from server.", null);
        com.tencent.mm.network.s sVar = j1.d().f66669d;
        if (sVar == null) {
            m2.j("MicroMsg.ReportManagerKvCheck", "dispatcher is null, just return.", null);
        } else {
            new sl3.k(g0Var.f148849n, g0Var.f148850o).doScene(sVar, new r0(g0Var));
        }
    }
}
