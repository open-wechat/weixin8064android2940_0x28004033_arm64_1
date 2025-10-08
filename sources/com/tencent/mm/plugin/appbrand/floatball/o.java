package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class o implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ji1.k0 f73700a;

    public o(ji1.k0 k0Var) {
        this.f73700a = k0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult appBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult = (AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult) appBrandProxyUIProcessTask$ProcessResult;
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(appBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult != null && appBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult.f73634d);
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onClose, checkFloatBallPermission isOK:%b", objArr);
        ji1.k0 k0Var = this.f73700a;
        if (k0Var != null) {
            k0Var.c((appBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult == null || !appBrandFloatBallPermissionHelper$CheckFloatBallPermissionResult.f73634d) ? ji1.j0.Cancel : ji1.j0.Allow);
        }
    }
}
