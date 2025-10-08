package com.tencent.mm.plugin.appbrand.floatball;

/* loaded from: classes8.dex */
public class r implements ji1.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f73709a;

    public r(s sVar) {
        this.f73709a = sVar;
    }

    @Override // ji1.k0
    public void c(ji1.j0 j0Var) {
        AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult appBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult = new AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult();
        appBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult.f73634d = j0Var.h();
        this.f73709a.finishProcess(appBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult);
    }
}
