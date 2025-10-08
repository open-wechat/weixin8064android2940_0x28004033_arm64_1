package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f154337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f154338e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f154339f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f154340g;

    public c6(d6 d6Var, String str, boolean z16, int i16, int i17) {
        this.f154337d = str;
        this.f154338e = z16;
        this.f154339f = i16;
        this.f154340g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$6");
        if (!n3.K(this.f154337d)) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$6");
            return;
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new n3(this.f154337d, 0L, this.f154338e, this.f154339f, -1, 2, 64, this.f154340g));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$6");
    }
}
