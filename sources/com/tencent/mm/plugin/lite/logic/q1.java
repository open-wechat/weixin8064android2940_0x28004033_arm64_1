package com.tencent.mm.plugin.lite.logic;

/* loaded from: classes12.dex */
public class q1 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f135385a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMLiteAppScheduleData f135386b;

    public q1(z0 z0Var, String str, MMLiteAppScheduleData mMLiteAppScheduleData) {
        this.f135385a = str;
        this.f135386b = mMLiteAppScheduleData;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "create store fail.", null);
    }

    @Override // i40.f0
    public void success() {
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        MMLiteAppScheduleData mMLiteAppScheduleData = this.f135386b;
        ((com.tencent.mm.feature.lite.i) g0Var).lb(this.f135385a, mMLiteAppScheduleData.f135270f, mMLiteAppScheduleData.f135271g);
    }
}
