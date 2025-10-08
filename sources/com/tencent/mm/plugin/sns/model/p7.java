package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f154819d;

    /* renamed from: e */
    public final /* synthetic */ k8 f154820e;

    public p7(String str, k8 k8Var) {
        this.f154819d = str;
        this.f154820e = k8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager$loadUnFoldWsUserName$1$1$1");
        SnsMethodCalculate.markStartTimeMs("access$getWsFoldMMKV$p", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
        SnsMethodCalculate.markEndTimeMs("access$getWsFoldMMKV$p", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager");
        com.tencent.mm.sdk.platformtools.r4 r4Var = q7.f154858b;
        k8 k8Var = this.f154820e;
        r4Var.A(this.f154819d, k8Var.toString());
        StringBuilder sb6 = new StringBuilder("[loadUnFoldWsUserName] clear username = ");
        SnsMethodCalculate.markStartTimeMs("getUserName", "com.tencent.mm.plugin.sns.model.WsFoldData");
        SnsMethodCalculate.markEndTimeMs("getUserName", "com.tencent.mm.plugin.sns.model.WsFoldData");
        sb6.append(k8Var.f154609a);
        sb6.append(" all data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldManager", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsWsFoldManager$loadUnFoldWsUserName$1$1$1");
    }
}
