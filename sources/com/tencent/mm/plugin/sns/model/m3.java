package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.gy5;

/* loaded from: classes4.dex */
public class m3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ gy5 f154716d;

    /* renamed from: e */
    public final /* synthetic */ n3 f154717e;

    public m3(n3 n3Var, gy5 gy5Var) {
        this.f154717e = n3Var;
        this.f154716d = gy5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage$1");
        gy5 gy5Var = this.f154716d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUserPage", "doFetchByContinueID continueID:%s", pw3.x0.t0(gy5Var.f400389f));
        rg0.j1.i();
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        String str = gy5Var.f400388e;
        long j16 = gy5Var.f400389f;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        n3 n3Var = this.f154717e;
        boolean z16 = n3Var.f154738g;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        int i16 = gy5Var.f400390g;
        int i17 = n3Var.A;
        int i18 = gy5Var.f400393m;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        int i19 = n3Var.f154751w;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        int i26 = n3Var.B;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        int i27 = n3Var.D;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        s1Var.g(new n3(str, j16, z16, i16, i17, i18, i19, i26, i27 + 1));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage$1");
    }
}
