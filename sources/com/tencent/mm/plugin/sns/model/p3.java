package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.yy5;

/* loaded from: classes4.dex */
public class p3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ yy5 f154813d;

    /* renamed from: e */
    public final /* synthetic */ q3 f154814e;

    public p3(q3 q3Var, yy5 yy5Var) {
        this.f154814e = q3Var;
        this.f154813d = yy5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage$1");
        yy5 yy5Var = this.f154813d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "doFetchByContinueID continueID:%s", Long.valueOf(yy5Var.f415647f));
        rg0.j1.i();
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        String str = yy5Var.f415646e;
        long j16 = yy5Var.f415647f;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        q3 q3Var = this.f154814e;
        boolean z16 = q3Var.f154836g;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        int i16 = yy5Var.f415648g;
        int i17 = q3Var.f154852z;
        int i18 = yy5Var.f415651m;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        int i19 = q3Var.f154848v;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        int i26 = q3Var.A;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        int i27 = q3Var.C;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        s1Var.g(new q3(str, j16, z16, i16, i17, i18, i19, i26, i27 + 1));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage$1");
    }
}
