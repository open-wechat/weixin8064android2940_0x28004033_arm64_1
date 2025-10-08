package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class z5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f155059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f155060e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f155061f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f155062g;

    public z5(d6 d6Var, String str, boolean z16, int i16, int i17) {
        this.f155059d = str;
        this.f155060e = z16;
        this.f155061f = i16;
        this.f155062g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$3");
        if (!q3.K(this.f155059d)) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$3");
            return;
        }
        rg0.j1.i();
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        String str = this.f155059d;
        boolean z16 = this.f155060e;
        s1Var.g(new q3(str, 0L, z16, this.f155061f, -1, 0, z16 ? 4 : 8, this.f155062g));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$3");
    }
}
