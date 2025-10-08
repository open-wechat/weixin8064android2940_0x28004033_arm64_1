package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f155030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f155031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f155032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f155033g;

    public y5(d6 d6Var, String str, boolean z16, int i16, int i17) {
        this.f155030d = str;
        this.f155031e = z16;
        this.f155032f = i16;
        this.f155033g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$2");
        if (!n3.K(this.f155030d)) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$2");
            return;
        }
        rg0.j1.i();
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        String str = this.f155030d;
        boolean z16 = this.f155031e;
        s1Var.g(new n3(str, 0L, z16, this.f155032f, -1, 0, z16 ? 4 : 8, this.f155033g));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$2");
    }
}
