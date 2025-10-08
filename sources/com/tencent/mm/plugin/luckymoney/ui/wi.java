package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class wi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f138993e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xi f138994f;

    public wi(xi xiVar, String str, long j16) {
        this.f138994f = xiVar;
        this.f138992d = str;
        this.f138993e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.luckymoney.model.d3 d3Var = com.tencent.mm.plugin.luckymoney.model.d3.f136561a;
        xi xiVar = this.f138994f;
        d3Var.h(1, this.f138992d, xiVar.f139035c);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, xiVar.f139036d.f398299g.f399184x, 1, 2, Long.valueOf(this.f138993e));
    }
}
