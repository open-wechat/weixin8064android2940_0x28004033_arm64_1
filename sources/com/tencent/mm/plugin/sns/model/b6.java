package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f154288d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f154289e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f154290f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f154291g;

    public b6(d6 d6Var, String str, boolean z16, int i16, int i17) {
        this.f154288d = str;
        this.f154289e = z16;
        this.f154290f = i16;
        this.f154291g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$5");
        if (!q3.K(this.f154288d)) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$5");
            return;
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new q3(this.f154288d, 0L, this.f154289e, this.f154290f, -1, 1, 64, this.f154291g));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$5");
    }
}
