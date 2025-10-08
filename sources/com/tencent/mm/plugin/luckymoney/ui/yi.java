package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class yi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f139067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f139068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zi f139069f;

    public yi(zi ziVar, String str, long j16) {
        this.f139069f = ziVar;
        this.f139067d = str;
        this.f139068e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.luckymoney.model.d3 d3Var = com.tencent.mm.plugin.luckymoney.model.d3.f136561a;
        zi ziVar = this.f139069f;
        d3Var.h(1, this.f139067d, ziVar.f139107c);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, ziVar.f139108d.f398299g.f399184x, 1, 2, Long.valueOf(this.f139068e));
    }
}
