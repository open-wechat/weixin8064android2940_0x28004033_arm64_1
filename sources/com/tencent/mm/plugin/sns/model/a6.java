package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f154264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f154265e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f154266f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f154267g;

    public a6(d6 d6Var, String str, boolean z16, int i16, int i17) {
        this.f154264d = str;
        this.f154265e = z16;
        this.f154266f = i16;
        this.f154267g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$4");
        if (!n3.K(this.f154264d)) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$4");
            return;
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new n3(this.f154264d, 0L, this.f154265e, this.f154266f, -1, 1, 64, this.f154267g));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$4");
    }
}
