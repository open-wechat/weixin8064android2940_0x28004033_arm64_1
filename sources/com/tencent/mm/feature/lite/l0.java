package com.tencent.mm.feature.lite;

import com.tencent.mm.app.z3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class l0 implements z3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f63285d;

    public l0(i iVar) {
        this.f63285d = iVar;
    }

    @Override // com.tencent.mm.app.z3
    public void a(Thread thread, String str, Throwable th6) {
        i iVar = this.f63285d;
        if (iVar.f63239e) {
            m2.j("MicroMsg.LiteAppFeatureService", "LiteApp uncaughtException", null);
            iVar.Qd(Boolean.FALSE);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1293L, 3L, 1L);
            g0Var.kvStat(23380, "1");
        }
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
    }
}
