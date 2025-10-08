package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public final class s1 implements j11.v0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83351a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f83352b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j11.v0 f83353c;

    public s1(int i16, long j16, j11.v0 v0Var) {
        this.f83351a = i16;
        this.f83352b = j16;
        this.f83353c = v0Var;
    }

    @Override // j11.v0
    public void a(int i16, String str) {
        int i17;
        StringBuilder sb6 = new StringBuilder("onError, requestId:");
        sb6.append(this.f83351a);
        sb6.append(", errCode:");
        sb6.append(j11.u0.f275947a.a(i16));
        sb6.append(", errMsg:");
        sb6.append(str);
        sb6.append(", cost:");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - this.f83352b);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPreRenderColdStartService", sb6.toString(), null);
        j11.v0 v0Var = this.f83353c;
        if (v0Var != null) {
            v0Var.a(i16, str);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        switch (i16) {
            case -10:
                i17 = 10;
                break;
            case -9:
            default:
                i17 = 10000;
                break;
            case -8:
                i17 = 9;
                break;
            case -7:
                i17 = 8;
                break;
            case -6:
                i17 = 7;
                break;
            case -5:
                i17 = 6;
                break;
            case -4:
                i17 = 5;
                break;
            case -3:
                i17 = 4;
                break;
            case -2:
                i17 = 3;
                break;
            case -1:
                i17 = 2;
                break;
            case 0:
                i17 = 1;
                break;
        }
        g0Var.y(com.tencent.mm.minigame.r.CTRL_INDEX, i17);
    }

    @Override // j11.v0
    public void onSuccess() {
        StringBuilder sb6 = new StringBuilder("onSuccess, requestId:");
        sb6.append(this.f83351a);
        sb6.append(", cost:");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - this.f83352b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreRenderColdStartService", sb6.toString(), null);
        j11.v0 v0Var = this.f83353c;
        if (v0Var != null) {
            v0Var.onSuccess();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.minigame.r.CTRL_INDEX, 1);
    }
}
